package com.yurii.pavlenko;

/**
 * Inventory simulation demonstrating array index Stack Trace analysis.
 */
public class Solution {

    public static void main(String[] args) {
        // Player's inventory can hold exactly 3 artifacts
        int[] playerInventory = {101, 102, 103};

        // Simulating an attempt to find an artifact in a non-existent 5th slot
        // This line will trigger an ArrayIndexOutOfBoundsException
        int mysticalArtifact = playerInventory[5];

        // This line will never be reached
        System.out.println("Artifact ID: " + mysticalArtifact);
    }
}