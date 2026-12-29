// SPDX-License-Identifier: MIT
// Copyright (c) 2026 mrphyslaw
package com.romraider.maps.checksum;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/** Program checksum for the stock L3M7EH000 layout. */
public final class ChecksumMAZDAL3M7EH implements ChecksumManager {
    private static final int LENGTH = 0x100000;
    private static final int START = 0x48000;
    private static final int TARGET = 0x5AA55AA5;
    private static final int ID_OFFSET = 0x2A624;
    private static final byte[] ID = "L3M7EH000L3T6061".getBytes(StandardCharsets.US_ASCII);
    // The first word is the sum correction; executable code begins at START + 8.
    private static final int CORRECTION = START;
    private static final byte[] LOOP_HASH = java.util.Base64.getDecoder().decode(
        "kF4xRxsWXBVsnXv/u+F4klbovwreYW3GwRIEeEKXJ0w=");

    @Override public void configure(Map<String, String> attributes) {
        if (attributes.size() != 1 || !"MAZDAL3M7EH".equals(attributes.get("type")))
            throw new IllegalArgumentException("Unsupported Mazda L3M7EH checksum configuration");
    }
    @Override public int getNumberOfChecksums() { return 1; }
    private static int word(byte[] data, int at) {
        return ((data[at] & 255) << 24) | ((data[at + 1] & 255) << 16)
            | ((data[at + 2] & 255) << 8) | (data[at + 3] & 255);
    }
    private static void checkProfile(byte[] data) {
        if (data == null || data.length != LENGTH)
            throw new IllegalArgumentException("Mazda L3M7EH checksum requires an exact 1 MiB image");
        for (int i = 0; i < ID.length; ++i)
            if (data[ID_OFFSET + i] != ID[i])
                throw new IllegalArgumentException("Mazda L3M7EH checksum software ID mismatch");
        if (data[0x8002] != (byte)0x5A || data[0x8003] != (byte)0xA5
                || data[LENGTH - 2] != (byte)0xA5 || data[LENGTH - 1] != (byte)0x5A)
            throw new IllegalArgumentException("Mazda L3M7EH integrity marker mismatch");
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            digest.update(data, 0xB8A50, 64);
            if (!MessageDigest.isEqual(LOOP_HASH, digest.digest()))
                throw new IllegalArgumentException("Mazda L3M7EH native checksum routine mismatch");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is unavailable", e);
        }
        if (word(data, 0xB8D90) != START || word(data, 0xB8D84) != LENGTH
                || word(data, 0xB8D50) != TARGET || word(data, START + 4) != 0xFFFFFFFF
                || word(data, START + 8) != 0x7FFC4F22)
            throw new IllegalArgumentException("Mazda L3M7EH checksum layout mismatch");
    }
    private static int sum(byte[] data) {
        int total = 0;
        for (int at = START; at < LENGTH; at += 4) total += word(data, at);
        return total;
    }
    @Override public int validate(byte[] data) {
        checkProfile(data);
        return sum(data) == TARGET ? 1 : 0;
    }
    @Override public int update(byte[] data) {
        checkProfile(data);
        int current = sum(data);
        if (current == TARGET) return 0;
        int replacement = word(data, CORRECTION) + TARGET - current;
        data[CORRECTION] = (byte)(replacement >>> 24);
        data[CORRECTION + 1] = (byte)(replacement >>> 16);
        data[CORRECTION + 2] = (byte)(replacement >>> 8);
        data[CORRECTION + 3] = (byte)replacement;
        if (sum(data) != TARGET) throw new IllegalStateException("Mazda checksum correction failed");
        return 1;
    }
}
