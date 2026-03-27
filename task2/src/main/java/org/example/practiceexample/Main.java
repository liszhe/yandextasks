package org.example.practiceexample;

import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String[] string = reader.readLine().trim().split(" ");
        int height = Integer.parseInt(string[0]);
        int weight = Integer.parseInt(string[1]);

        int[][] arr = new int[height][weight];

        for (int i = 0; i < height; i++) {
            String[] line = reader.readLine().split(" ");
            for (int j = 0; j < weight; j++) {
                arr[i][j] = Integer.parseInt(line[j]);
            }
        }

        int score = arr[0][0];
        int previousScore = 0;
        int step = 0;

        for (int h = 0; h < height; h++) {
            while (step <= weight) {
                if (step != weight) {
                    if (arr[h][step + 1] <= arr[h + 1][step] && previousScore + arr[h][step + 1] <= previousScore + arr[h + 1][step]) {
                        previousScore += arr[h][step + 1];
                        step++;
                    }else if(arr[h][step + 1] > arr[h + 1][step] && previousScore + arr[h][step + 1] > previousScore + arr[h + 1][step]){
                        previousScore += arr[h + 1][step];
                        h++;
                    }
                }
            }
        }
        writer.close();
    }
}