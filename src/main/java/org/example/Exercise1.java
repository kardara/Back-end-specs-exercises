package org.example;

public class Exercise1 {
    public static void main(String[] args){
        String encoded = "jgnnq yqtnf";
        System.out.println(decode(encoded));

    }

    public static String decode(String encode){
        StringBuilder decoded = new StringBuilder();

        for( char c : encode.toCharArray()){
            if (c != ' ') {
                decoded.append((char) (c - 2));
            } else {
                decoded.append(c);
            }
        }
        return decoded.toString();
    }
}
