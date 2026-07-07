package com.tencent.tinker.commons.dexpatcher.struct;

/* JADX INFO: loaded from: classes.dex */
public final class PatchOperation<T> {
    public static final int OP_ADD = 1;
    public static final int OP_DEL = 0;
    public static final int OP_REPLACE = 2;
    public int index;
    public T newItem;
    public int op;

    public PatchOperation(int i, int i2) {
        this(i, i2, null);
    }

    public PatchOperation(int i, int i2, T t) {
        this.op = i;
        this.index = i2;
        this.newItem = t;
    }

    public static String translateOpToString(int i) {
        switch (i) {
            case 0:
                return "OP_DEL";
            case 1:
                return "OP_ADD";
            case 2:
                return "OP_REPLACE";
            default:
                return "OP_UNKNOWN";
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String strTranslateOpToString = translateOpToString(this.op);
        sb.append('{');
        sb.append("op: ").append(strTranslateOpToString).append(", index: ").append(this.index).append(", newItem: ").append(this.newItem);
        sb.append('}');
        return sb.toString();
    }
}
