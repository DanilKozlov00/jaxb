package com.tencent.tinker.android.dx.instruction;

import com.tencent.tinker.android.dex.DexException;
import com.tencent.tinker.android.dx.util.Hex;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class InstructionReader {
    private final ShortArrayCodeInput codeIn;

    public InstructionReader(ShortArrayCodeInput shortArrayCodeInput) {
        this.codeIn = shortArrayCodeInput;
    }

    public void accept(InstructionVisitor instructionVisitor) throws EOFException {
        this.codeIn.reset();
        while (this.codeIn.hasMore()) {
            int iCursor = this.codeIn.cursor();
            int i = this.codeIn.read();
            int iExtractOpcodeFromUnit = Opcodes.extractOpcodeFromUnit(i);
            switch (iExtractOpcodeFromUnit) {
                case -1:
                    instructionVisitor.visitZeroRegisterInsn(iCursor, i, 0, 1, 0, 0L);
                    break;
                case 0:
                case 14:
                    instructionVisitor.visitZeroRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, 0, InstructionCodec.byte1(i));
                    break;
                case 1:
                case 4:
                case 7:
                case 33:
                case 123:
                case 124:
                case 125:
                case Opcodes.NOT_LONG /* 126 */:
                case Opcodes.NEG_FLOAT /* 127 */:
                case 128:
                case Opcodes.INT_TO_LONG /* 129 */:
                case Opcodes.INT_TO_FLOAT /* 130 */:
                case Opcodes.INT_TO_DOUBLE /* 131 */:
                case Opcodes.LONG_TO_INT /* 132 */:
                case Opcodes.LONG_TO_FLOAT /* 133 */:
                case Opcodes.LONG_TO_DOUBLE /* 134 */:
                case Opcodes.FLOAT_TO_INT /* 135 */:
                case Opcodes.FLOAT_TO_LONG /* 136 */:
                case Opcodes.FLOAT_TO_DOUBLE /* 137 */:
                case Opcodes.DOUBLE_TO_INT /* 138 */:
                case Opcodes.DOUBLE_TO_LONG /* 139 */:
                case Opcodes.DOUBLE_TO_FLOAT /* 140 */:
                case Opcodes.INT_TO_BYTE /* 141 */:
                case Opcodes.INT_TO_CHAR /* 142 */:
                case Opcodes.INT_TO_SHORT /* 143 */:
                case Opcodes.ADD_INT_2ADDR /* 176 */:
                case Opcodes.SUB_INT_2ADDR /* 177 */:
                case Opcodes.MUL_INT_2ADDR /* 178 */:
                case Opcodes.DIV_INT_2ADDR /* 179 */:
                case 180:
                case 181:
                case 182:
                case 183:
                case 184:
                case Opcodes.SHR_INT_2ADDR /* 185 */:
                case Opcodes.USHR_INT_2ADDR /* 186 */:
                case Opcodes.ADD_LONG_2ADDR /* 187 */:
                case Opcodes.SUB_LONG_2ADDR /* 188 */:
                case Opcodes.MUL_LONG_2ADDR /* 189 */:
                case Opcodes.DIV_LONG_2ADDR /* 190 */:
                case Opcodes.REM_LONG_2ADDR /* 191 */:
                case Opcodes.AND_LONG_2ADDR /* 192 */:
                case Opcodes.OR_LONG_2ADDR /* 193 */:
                case Opcodes.XOR_LONG_2ADDR /* 194 */:
                case 195:
                case Opcodes.SHR_LONG_2ADDR /* 196 */:
                case Opcodes.USHR_LONG_2ADDR /* 197 */:
                case Opcodes.ADD_FLOAT_2ADDR /* 198 */:
                case Opcodes.SUB_FLOAT_2ADDR /* 199 */:
                case 200:
                case 201:
                case 202:
                case 203:
                case 204:
                case 205:
                case 206:
                case 207:
                    instructionVisitor.visitTwoRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, 0, 0L, InstructionCodec.nibble2(i), InstructionCodec.nibble3(i));
                    break;
                case 2:
                case 5:
                case 8:
                    instructionVisitor.visitTwoRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, 0, 0L, InstructionCodec.byte1(i), this.codeIn.read());
                    break;
                case 3:
                case 6:
                case 9:
                    instructionVisitor.visitTwoRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, 0, InstructionCodec.byte1(i), this.codeIn.read(), this.codeIn.read());
                    break;
                case 10:
                case 11:
                case 12:
                case 13:
                case 15:
                case 16:
                case 17:
                case 29:
                case 30:
                case 39:
                    instructionVisitor.visitOneRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, 0, 0L, InstructionCodec.byte1(i));
                    break;
                case 18:
                    instructionVisitor.visitOneRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, 0, (InstructionCodec.nibble3(i) << 28) >> 28, InstructionCodec.nibble2(i));
                    break;
                case 19:
                case 22:
                    instructionVisitor.visitOneRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, 0, (short) this.codeIn.read(), InstructionCodec.byte1(i));
                    break;
                case 20:
                case 23:
                    instructionVisitor.visitOneRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, 0, this.codeIn.readInt(), InstructionCodec.byte1(i));
                    break;
                case 21:
                case 25:
                    int iByte0 = InstructionCodec.byte0(i);
                    instructionVisitor.visitOneRegisterInsn(iCursor, iByte0, 0, 1, 0, ((long) ((short) this.codeIn.read())) << (iByte0 == 21 ? (char) 16 : '0'), InstructionCodec.byte1(i));
                    break;
                case 24:
                    instructionVisitor.visitOneRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, 0, this.codeIn.readLong(), InstructionCodec.byte1(i));
                    break;
                case 26:
                case 28:
                case 31:
                case 34:
                case 96:
                case 97:
                case 98:
                case 99:
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                case 105:
                case 106:
                case 107:
                case 108:
                case 109:
                    int iByte02 = InstructionCodec.byte0(i);
                    instructionVisitor.visitOneRegisterInsn(iCursor, iByte02, this.codeIn.read(), InstructionCodec.getInstructionIndexType(iByte02), 0, 0L, InstructionCodec.byte1(i));
                    break;
                case 27:
                    int iByte03 = InstructionCodec.byte0(i);
                    instructionVisitor.visitOneRegisterInsn(iCursor, iByte03, this.codeIn.readInt(), InstructionCodec.getInstructionIndexType(iByte03), 0, 0L, InstructionCodec.byte1(i));
                    break;
                case 32:
                case 35:
                case 82:
                case 83:
                case 84:
                case 85:
                case 86:
                case 87:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                case 93:
                case 94:
                case 95:
                    int iByte04 = InstructionCodec.byte0(i);
                    instructionVisitor.visitTwoRegisterInsn(iCursor, iByte04, this.codeIn.read(), InstructionCodec.getInstructionIndexType(iByte04), 0, 0L, InstructionCodec.nibble2(i), InstructionCodec.nibble3(i));
                    break;
                case 36:
                case 110:
                case 111:
                case 112:
                case 113:
                case 114:
                    int iByte05 = InstructionCodec.byte0(i);
                    int iNibble2 = InstructionCodec.nibble2(i);
                    int iNibble3 = InstructionCodec.nibble3(i);
                    int i2 = this.codeIn.read();
                    int i3 = this.codeIn.read();
                    int iNibble0 = InstructionCodec.nibble0(i3);
                    int iNibble1 = InstructionCodec.nibble1(i3);
                    int iNibble22 = InstructionCodec.nibble2(i3);
                    int iNibble32 = InstructionCodec.nibble3(i3);
                    int instructionIndexType = InstructionCodec.getInstructionIndexType(iByte05);
                    switch (iNibble3) {
                        case 0:
                            instructionVisitor.visitZeroRegisterInsn(iCursor, iByte05, i2, instructionIndexType, 0, 0L);
                            break;
                        case 1:
                            instructionVisitor.visitOneRegisterInsn(iCursor, iByte05, i2, instructionIndexType, 0, 0L, iNibble0);
                            break;
                        case 2:
                            instructionVisitor.visitTwoRegisterInsn(iCursor, iByte05, i2, instructionIndexType, 0, 0L, iNibble0, iNibble1);
                            break;
                        case 3:
                            instructionVisitor.visitThreeRegisterInsn(iCursor, iByte05, i2, instructionIndexType, 0, 0L, iNibble0, iNibble1, iNibble22);
                            break;
                        case 4:
                            instructionVisitor.visitFourRegisterInsn(iCursor, iByte05, i2, instructionIndexType, 0, 0L, iNibble0, iNibble1, iNibble22, iNibble32);
                            break;
                        case 5:
                            instructionVisitor.visitFiveRegisterInsn(iCursor, iByte05, i2, instructionIndexType, 0, 0L, iNibble0, iNibble1, iNibble22, iNibble32, iNibble2);
                            break;
                        default:
                            throw new DexException("bogus registerCount: " + Hex.uNibble(iNibble3));
                    }
                    break;
                case 37:
                case 116:
                case 117:
                case 118:
                case 119:
                case 120:
                    int iByte06 = InstructionCodec.byte0(i);
                    instructionVisitor.visitRegisterRangeInsn(iCursor, iByte06, this.codeIn.read(), InstructionCodec.getInstructionIndexType(iByte06), 0, 0L, this.codeIn.read(), InstructionCodec.byte1(i));
                    break;
                case 38:
                case 43:
                case 44:
                    int iByte07 = InstructionCodec.byte0(i);
                    int iByte1 = InstructionCodec.byte1(i);
                    int i4 = iCursor + this.codeIn.readInt();
                    switch (iByte07) {
                        case 43:
                        case 44:
                            this.codeIn.setBaseAddress(i4 + 1, iCursor);
                            break;
                    }
                    instructionVisitor.visitOneRegisterInsn(iCursor, iByte07, 0, 1, i4, 0L, iByte1);
                    break;
                case 40:
                    instructionVisitor.visitZeroRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, iCursor + ((byte) InstructionCodec.byte1(i)), 0L);
                    break;
                case 41:
                    instructionVisitor.visitZeroRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, iCursor + ((short) this.codeIn.read()), InstructionCodec.byte1(i));
                    break;
                case 42:
                    instructionVisitor.visitZeroRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, iCursor + this.codeIn.readInt(), InstructionCodec.byte1(i));
                    break;
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 68:
                case 69:
                case 70:
                case 71:
                case 72:
                case 73:
                case 74:
                case 75:
                case 76:
                case 77:
                case 78:
                case 79:
                case 80:
                case 81:
                case Opcodes.ADD_INT /* 144 */:
                case Opcodes.SUB_INT /* 145 */:
                case Opcodes.MUL_INT /* 146 */:
                case Opcodes.DIV_INT /* 147 */:
                case Opcodes.REM_INT /* 148 */:
                case Opcodes.AND_INT /* 149 */:
                case 150:
                case 151:
                case 152:
                case 153:
                case 154:
                case 155:
                case 156:
                case 157:
                case 158:
                case 159:
                case 160:
                case 161:
                case 162:
                case Opcodes.SHL_LONG /* 163 */:
                case Opcodes.SHR_LONG /* 164 */:
                case Opcodes.USHR_LONG /* 165 */:
                case Opcodes.ADD_FLOAT /* 166 */:
                case Opcodes.SUB_FLOAT /* 167 */:
                case Opcodes.MUL_FLOAT /* 168 */:
                case Opcodes.DIV_FLOAT /* 169 */:
                case Opcodes.REM_FLOAT /* 170 */:
                case Opcodes.ADD_DOUBLE /* 171 */:
                case Opcodes.SUB_DOUBLE /* 172 */:
                case Opcodes.MUL_DOUBLE /* 173 */:
                case Opcodes.DIV_DOUBLE /* 174 */:
                case Opcodes.REM_DOUBLE /* 175 */:
                    int iByte08 = InstructionCodec.byte0(i);
                    int iByte12 = InstructionCodec.byte1(i);
                    int i5 = this.codeIn.read();
                    instructionVisitor.visitThreeRegisterInsn(iCursor, iByte08, 0, 1, 0, 0L, iByte12, InstructionCodec.byte0(i5), InstructionCodec.byte1(i5));
                    break;
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                    instructionVisitor.visitTwoRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, iCursor + ((short) this.codeIn.read()), 0L, InstructionCodec.nibble2(i), InstructionCodec.nibble3(i));
                    break;
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                    instructionVisitor.visitOneRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, iCursor + ((short) this.codeIn.read()), 0L, InstructionCodec.byte1(i));
                    break;
                case 208:
                case 209:
                case Opcodes.MUL_INT_LIT16 /* 210 */:
                case Opcodes.DIV_INT_LIT16 /* 211 */:
                case Opcodes.REM_INT_LIT16 /* 212 */:
                case Opcodes.AND_INT_LIT16 /* 213 */:
                case Opcodes.OR_INT_LIT16 /* 214 */:
                case Opcodes.XOR_INT_LIT16 /* 215 */:
                    instructionVisitor.visitTwoRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, 0, (short) this.codeIn.read(), InstructionCodec.nibble2(i), InstructionCodec.nibble3(i));
                    break;
                case Opcodes.ADD_INT_LIT8 /* 216 */:
                case Opcodes.RSUB_INT_LIT8 /* 217 */:
                case Opcodes.MUL_INT_LIT8 /* 218 */:
                case Opcodes.DIV_INT_LIT8 /* 219 */:
                case Opcodes.REM_INT_LIT8 /* 220 */:
                case Opcodes.AND_INT_LIT8 /* 221 */:
                case Opcodes.OR_INT_LIT8 /* 222 */:
                case 223:
                case 224:
                case 225:
                case 226:
                    instructionVisitor.visitTwoRegisterInsn(iCursor, InstructionCodec.byte0(i), 0, 1, 0, (byte) InstructionCodec.byte1(r0), InstructionCodec.byte1(i), InstructionCodec.byte0(this.codeIn.read()));
                    break;
                case 256:
                    int iBaseAddressForCursor = this.codeIn.baseAddressForCursor();
                    int i6 = this.codeIn.read();
                    int i7 = this.codeIn.readInt();
                    int[] iArr = new int[i6];
                    for (int i8 = 0; i8 < i6; i8++) {
                        iArr[i8] = this.codeIn.readInt() + iBaseAddressForCursor;
                    }
                    instructionVisitor.visitPackedSwitchPayloadInsn(iCursor, i, i7, iArr);
                    break;
                case 512:
                    int iBaseAddressForCursor2 = this.codeIn.baseAddressForCursor();
                    int i9 = this.codeIn.read();
                    int[] iArr2 = new int[i9];
                    int[] iArr3 = new int[i9];
                    for (int i10 = 0; i10 < i9; i10++) {
                        iArr2[i10] = this.codeIn.readInt();
                    }
                    for (int i11 = 0; i11 < i9; i11++) {
                        iArr3[i11] = this.codeIn.readInt() + iBaseAddressForCursor2;
                    }
                    instructionVisitor.visitSparseSwitchPayloadInsn(iCursor, i, iArr2, iArr3);
                    break;
                case Opcodes.FILL_ARRAY_DATA_PAYLOAD /* 768 */:
                    int i12 = this.codeIn.read();
                    int i13 = this.codeIn.readInt();
                    switch (i12) {
                        case 1:
                            byte[] bArr = new byte[i13];
                            int i14 = 0;
                            int i15 = 0;
                            boolean z = true;
                            while (i15 < i13) {
                                if (z) {
                                    i14 = this.codeIn.read();
                                }
                                bArr[i15] = (byte) (i14 & 255);
                                i15++;
                                i14 >>= 8;
                                z = !z;
                            }
                            instructionVisitor.visitFillArrayDataPayloadInsn(iCursor, i, bArr, bArr.length, 1);
                            break;
                        case 2:
                            short[] sArr = new short[i13];
                            for (int i16 = 0; i16 < i13; i16++) {
                                sArr[i16] = (short) this.codeIn.read();
                            }
                            instructionVisitor.visitFillArrayDataPayloadInsn(iCursor, i, sArr, sArr.length, 2);
                            break;
                        case 3:
                        case 5:
                        case 6:
                        case 7:
                        default:
                            throw new DexException("bogus element_width: " + Hex.u2(i12));
                        case 4:
                            int[] iArr4 = new int[i13];
                            for (int i17 = 0; i17 < i13; i17++) {
                                iArr4[i17] = this.codeIn.readInt();
                            }
                            instructionVisitor.visitFillArrayDataPayloadInsn(iCursor, i, iArr4, iArr4.length, 4);
                            break;
                        case 8:
                            long[] jArr = new long[i13];
                            for (int i18 = 0; i18 < i13; i18++) {
                                jArr[i18] = this.codeIn.readLong();
                            }
                            instructionVisitor.visitFillArrayDataPayloadInsn(iCursor, i, jArr, jArr.length, 8);
                            break;
                    }
                    break;
                default:
                    throw new IllegalStateException("Unknown opcode: " + Hex.u4(iExtractOpcodeFromUnit));
            }
        }
    }
}
