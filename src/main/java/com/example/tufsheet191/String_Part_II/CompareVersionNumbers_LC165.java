package com.example.tufsheet191.String_Part_II;

public class CompareVersionNumbers_LC165 {
    public static void main(String[] args) {
        /**
         * Example 1:
         * Input: version1 = "1.2", version2 = "1.10"
         * Output: -1
         * Explanation:
         * version1's second revision is "2" and version2's second revision is "10": 2 < 10, so version1 < version2.
         *
         * Example 2:
         * Input: version1 = "1.01", version2 = "1.001"
         * Output: 0
         * Explanation:
         * Ignoring leading zeroes, both "01" and "001" represent the same integer "1".
         *
         * Example 3:
         * Input: version1 = "1.0", version2 = "1.0.0.0"
         * Output: 0
         * Explanation:
         * version1 has less revisions, which means every missing revision are treated as "0".
         * */

//        System.out.println(compareVersion("1.2", "1.10")); // -1
//        System.out.println(compareVersion("1.01", "1.001")); // 0
//        System.out.println(compareVersion("1.0", "1.0.0.0")); // 0
        System.out.println(compareVersion("1.0.1", "1")); // 0

    }

    public static int compareVersion(String version1, String version2) {
        String[] strArr1 = version1.split("\\.");
        String[] strArr2 = version2.split("\\.");
        int n1 = strArr1.length;
        int n2 = strArr2.length;
        int smaller = n1 > n2 ? n2 : n1;
        int count = 0;
        for(count = 0; count < smaller; count++) {
            if(Integer.parseInt(strArr1[count]) == Integer.parseInt(strArr2[count]))
                continue;
            else if (Integer.parseInt(strArr1[count]) < Integer.parseInt(strArr2[count]))
                return -1;
            else
                return 1;
        }
        if(n1 > n2) {
            while(count < n1) {
                if (Integer.parseInt(strArr1[count++]) > 0)
                    return 1;
            }
        } else {
            while(count < n2) {
                if (Integer.parseInt(strArr2[count++]) > 0)
                    return -1;
            }
        }
        return 0;
    }
}
