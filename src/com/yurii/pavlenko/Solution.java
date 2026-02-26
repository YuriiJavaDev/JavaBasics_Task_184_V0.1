package com.yurii.pavlenko;

import java.util.ArrayList;
import java.util.List;

/**
 * Digital archive manager demonstrating basic ArrayList operations.
 */
public class Solution {

    public static void main(String[] args) {
        // Initialize a dynamic list to store artifact identifiers
        List<Integer> artifactArchive = new ArrayList<>();

        // Add the new artifact ID to the archive
        artifactArchive.add(42);

        // Retrieve the first added identifier using its index (0)
        int firstArtifactId = artifactArchive.get(0);

        // Display the unique code to confirm recording
        System.out.println("Artifact successfully recorded. Unique ID: " + firstArtifactId);
    }
}