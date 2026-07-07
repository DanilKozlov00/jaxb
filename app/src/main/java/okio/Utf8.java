package okio;

/* JADX INFO: loaded from: classes.dex */
public final class Utf8 {
    private Utf8() {
    }

    public static long a(String str) {
        return a(str, 0, str.length());
    }

    public static long a(String str, int i, int i2) {
        int i3;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        long j = 0;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                j++;
                i3 = i + 1;
            } else if (cCharAt < 2048) {
                j += 2;
                i3 = i + 1;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                j += 3;
                i3 = i + 1;
            } else {
                char cCharAt2 = i + 1 < i2 ? str.charAt(i + 1) : (char) 0;
                if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                    j++;
                    i3 = i + 1;
                } else {
                    j += 4;
                    i3 = i + 2;
                }
            }
            i = i3;
        }
        return j;
    }
}
