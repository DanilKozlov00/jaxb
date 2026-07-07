package com.tencent.tinker.android.dex;

import com.tencent.tinker.android.dex.TableOfContents;
import com.tencent.tinker.android.dex.util.CompareUtils;

/* JADX INFO: loaded from: classes.dex */
public final class ClassData extends TableOfContents.Section.Item<ClassData> {
    public Method[] directMethods;
    public Field[] instanceFields;
    public Field[] staticFields;
    public Method[] virtualMethods;

    public ClassData(int i, Field[] fieldArr, Field[] fieldArr2, Method[] methodArr, Method[] methodArr2) {
        super(i);
        this.staticFields = fieldArr;
        this.instanceFields = fieldArr2;
        this.directMethods = methodArr;
        this.virtualMethods = methodArr2;
    }

    @Override // java.lang.Comparable
    public int compareTo(ClassData classData) {
        int iAArrCompare = CompareUtils.aArrCompare(this.staticFields, classData.staticFields);
        if (iAArrCompare == 0) {
            int iAArrCompare2 = CompareUtils.aArrCompare(this.instanceFields, classData.instanceFields);
            if (iAArrCompare2 == 0) {
                int iAArrCompare3 = CompareUtils.aArrCompare(this.directMethods, classData.directMethods);
                return iAArrCompare3 == 0 ? CompareUtils.aArrCompare(this.virtualMethods, classData.virtualMethods) : iAArrCompare3;
            }
            return iAArrCompare2;
        }
        return iAArrCompare;
    }

    @Override // com.tencent.tinker.android.dex.TableOfContents.Section.Item
    public int byteCountInDex() {
        return Leb128.unsignedLeb128Size(this.staticFields.length) + Leb128.unsignedLeb128Size(this.instanceFields.length) + Leb128.unsignedLeb128Size(this.directMethods.length) + Leb128.unsignedLeb128Size(this.virtualMethods.length) + calcFieldsSize(this.staticFields) + calcFieldsSize(this.instanceFields) + calcMethodsSize(this.directMethods) + calcMethodsSize(this.virtualMethods);
    }

    private int calcFieldsSize(Field[] fieldArr) {
        int length = fieldArr.length;
        int i = 0;
        int i2 = 0;
        int iUnsignedLeb128Size = 0;
        while (i < length) {
            Field field = fieldArr[i];
            int i3 = field.fieldIndex - i2;
            int i4 = field.fieldIndex;
            iUnsignedLeb128Size += Leb128.unsignedLeb128Size(i3) + Leb128.unsignedLeb128Size(field.accessFlags);
            i++;
            i2 = i4;
        }
        return iUnsignedLeb128Size;
    }

    private int calcMethodsSize(Method[] methodArr) {
        int length = methodArr.length;
        int i = 0;
        int i2 = 0;
        int iUnsignedLeb128Size = 0;
        while (i < length) {
            Method method = methodArr[i];
            int i3 = method.methodIndex - i2;
            int i4 = method.methodIndex;
            iUnsignedLeb128Size += Leb128.unsignedLeb128Size(i3) + Leb128.unsignedLeb128Size(method.accessFlags) + Leb128.unsignedLeb128Size(method.codeOffset);
            i++;
            i2 = i4;
        }
        return iUnsignedLeb128Size;
    }

    public static class Field implements Comparable<Field> {
        public int accessFlags;
        public int fieldIndex;

        public Field(int i, int i2) {
            this.fieldIndex = i;
            this.accessFlags = i2;
        }

        @Override // java.lang.Comparable
        public int compareTo(Field field) {
            int iUCompare = CompareUtils.uCompare(this.fieldIndex, field.fieldIndex);
            return iUCompare != 0 ? iUCompare : CompareUtils.sCompare(this.accessFlags, field.accessFlags);
        }
    }

    public static class Method implements Comparable<Method> {
        public int accessFlags;
        public int codeOffset;
        public int methodIndex;

        public Method(int i, int i2, int i3) {
            this.methodIndex = i;
            this.accessFlags = i2;
            this.codeOffset = i3;
        }

        @Override // java.lang.Comparable
        public int compareTo(Method method) {
            int iUCompare = CompareUtils.uCompare(this.methodIndex, method.methodIndex);
            if (iUCompare == 0) {
                int iSCompare = CompareUtils.sCompare(this.accessFlags, method.accessFlags);
                return iSCompare == 0 ? CompareUtils.sCompare(this.codeOffset, method.codeOffset) : iSCompare;
            }
            return iUCompare;
        }
    }
}
