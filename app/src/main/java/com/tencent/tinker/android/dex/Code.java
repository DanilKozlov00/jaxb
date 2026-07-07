package com.tencent.tinker.android.dex;

import com.tencent.tinker.android.dex.TableOfContents;
import com.tencent.tinker.android.dex.util.CompareUtils;

/* JADX INFO: loaded from: classes.dex */
public final class Code extends TableOfContents.Section.Item<Code> {
    public CatchHandler[] catchHandlers;
    public int debugInfoOffset;
    public int insSize;
    public short[] instructions;
    public int outsSize;
    public int registersSize;
    public Try[] tries;

    public Code(int i, int i2, int i3, int i4, int i5, short[] sArr, Try[] tryArr, CatchHandler[] catchHandlerArr) {
        super(i);
        this.registersSize = i2;
        this.insSize = i3;
        this.outsSize = i4;
        this.debugInfoOffset = i5;
        this.instructions = sArr;
        this.tries = tryArr;
        this.catchHandlers = catchHandlerArr;
    }

    @Override // java.lang.Comparable
    public int compareTo(Code code) {
        int iSCompare = CompareUtils.sCompare(this.registersSize, code.registersSize);
        if (iSCompare == 0) {
            int iSCompare2 = CompareUtils.sCompare(this.insSize, code.insSize);
            if (iSCompare2 == 0) {
                int iSCompare3 = CompareUtils.sCompare(this.outsSize, code.outsSize);
                if (iSCompare3 == 0) {
                    int iSCompare4 = CompareUtils.sCompare(this.debugInfoOffset, code.debugInfoOffset);
                    if (iSCompare4 == 0) {
                        int iUArrCompare = CompareUtils.uArrCompare(this.instructions, code.instructions);
                        if (iUArrCompare == 0) {
                            int iAArrCompare = CompareUtils.aArrCompare(this.tries, code.tries);
                            return iAArrCompare == 0 ? CompareUtils.aArrCompare(this.catchHandlers, code.catchHandlers) : iAArrCompare;
                        }
                        return iUArrCompare;
                    }
                    return iSCompare4;
                }
                return iSCompare3;
            }
            return iSCompare2;
        }
        return iSCompare;
    }

    @Override // com.tencent.tinker.android.dex.TableOfContents.Section.Item
    public int byteCountInDex() {
        int iSignedLeb128Size;
        int length = this.instructions.length;
        int length2 = (length * 2) + 16;
        if (this.tries.length > 0) {
            if ((length & 1) == 1) {
                length2 += 2;
            }
            length2 = length2 + (this.tries.length * 8) + Leb128.unsignedLeb128Size(this.catchHandlers.length);
            CatchHandler[] catchHandlerArr = this.catchHandlers;
            int length3 = catchHandlerArr.length;
            int i = 0;
            while (i < length3) {
                CatchHandler catchHandler = catchHandlerArr[i];
                int length4 = catchHandler.typeIndexes.length;
                if (catchHandler.catchAllAddress != -1) {
                    iSignedLeb128Size = length2 + Leb128.signedLeb128Size(-length4) + Leb128.unsignedLeb128Size(catchHandler.catchAllAddress);
                } else {
                    iSignedLeb128Size = length2 + Leb128.signedLeb128Size(length4);
                }
                int iUnsignedLeb128Size = iSignedLeb128Size;
                for (int i2 = 0; i2 < length4; i2++) {
                    iUnsignedLeb128Size += Leb128.unsignedLeb128Size(catchHandler.typeIndexes[i2]) + Leb128.unsignedLeb128Size(catchHandler.addresses[i2]);
                }
                i++;
                length2 = iUnsignedLeb128Size;
            }
        }
        return length2;
    }

    public static class Try implements Comparable<Try> {
        public int catchHandlerIndex;
        public int instructionCount;
        public int startAddress;

        public Try(int i, int i2, int i3) {
            this.startAddress = i;
            this.instructionCount = i2;
            this.catchHandlerIndex = i3;
        }

        @Override // java.lang.Comparable
        public int compareTo(Try r3) {
            int iSCompare = CompareUtils.sCompare(this.startAddress, r3.startAddress);
            if (iSCompare == 0) {
                int iSCompare2 = CompareUtils.sCompare(this.instructionCount, r3.instructionCount);
                return iSCompare2 == 0 ? CompareUtils.sCompare(this.catchHandlerIndex, r3.catchHandlerIndex) : iSCompare2;
            }
            return iSCompare;
        }
    }

    public static class CatchHandler implements Comparable<CatchHandler> {
        public int[] addresses;
        public int catchAllAddress;
        public int offset;
        public int[] typeIndexes;

        public CatchHandler(int[] iArr, int[] iArr2, int i, int i2) {
            this.typeIndexes = iArr;
            this.addresses = iArr2;
            this.catchAllAddress = i;
            this.offset = i2;
        }

        @Override // java.lang.Comparable
        public int compareTo(CatchHandler catchHandler) {
            int iSArrCompare = CompareUtils.sArrCompare(this.typeIndexes, catchHandler.typeIndexes);
            if (iSArrCompare == 0) {
                int iSArrCompare2 = CompareUtils.sArrCompare(this.addresses, catchHandler.addresses);
                return iSArrCompare2 == 0 ? CompareUtils.sCompare(this.catchAllAddress, catchHandler.catchAllAddress) : iSArrCompare2;
            }
            return iSArrCompare;
        }
    }
}
