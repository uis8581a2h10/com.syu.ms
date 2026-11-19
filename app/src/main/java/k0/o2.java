package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class o2 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8532c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8533d = 255;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f8534e = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{23, 9}, new int[]{24, 25}, new int[]{41, -1}, new int[]{48, 12}, new int[]{49, 25}, new int[]{50, 6}, new int[]{51, 74}, new int[]{52, 75}, new int[]{53, 22}, new int[]{54, 53}, new int[]{55, 18}, new int[]{56, 40}, new int[]{57, 41}, new int[]{58, 42}, new int[]{59, 43}, new int[]{60, 44}, new int[]{61, 45}, new int[]{62, 29}, new int[]{63, 71}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f8535f = {new int[]{129, 7}, new int[]{130, 8}, new int[]{131, 3}, new int[]{132, 4}, new int[]{133, 2}, new int[]{134, 18}, new int[]{135, 26}, new int[]{136, 18}, new int[]{137, 6}, new int[]{1, 40}, new int[]{2, 41}, new int[]{3, 42}, new int[]{4, 43}, new int[]{5, 44}, new int[]{6, 45}, new int[]{7, 25}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 29}, new int[]{11, 6}, new int[]{12, 21}, new int[]{13, 5}, new int[]{14, 74}, new int[]{15, 75}, new int[]{16, 22}, new int[]{17, 53}, new int[]{18, 18}, new int[]{19, 14}, new int[]{20, 70}, new int[]{48, 7}, new int[]{49, 8}, new int[]{50, 31}, new int[]{51, 30}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f8536g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f8537h = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o2 o2Var = o2.this;
            byte b2 = (byte) (o2Var.f8536g + 1);
            o2Var.f8536g = b2;
            if (b2 > 5) {
                l0.b0.o0(o2Var.f8537h);
                o2.this.f8536g = (byte) 0;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        if (pt.f9195c == 2) {
            ot otVar = this.f8513a;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 1;
            otVar.f8829f = 0;
            otVar.f8830g = 0;
        }
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        this.f8513a.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2;
        int[][] iArr2;
        int[][] iArr3;
        int[][] iArr4;
        byte b3 = bArr[i2];
        if (b3 == -16) {
            int i4 = i2 + 4;
            bArr[i4] = (byte) st.c(bArr[i4] & 255);
            int i5 = i2 + 5;
            bArr[i5] = (byte) st.c(bArr[i5] & 255);
            int i6 = i2 + 6;
            bArr[i6] = (byte) st.c(bArr[i6] & 255);
            st.M(new String(bArr, i2 + 2, i3 - 3));
        }
        if (b3 == 4) {
            byte b4 = bArr[i2 + 2];
            byte b5 = bArr[i2 + 3];
            byte b6 = bArr[i2 + 4];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b4 >> 6) & 1);
                st.z0(2, (b4 >> 7) & 1);
            } else {
                st.z0(1, (b4 >> 7) & 1);
                st.z0(2, (b4 >> 6) & 1);
            }
            st.z0(3, (b4 >> 5) & 1);
            st.z0(4, (b4 >> 4) & 1);
            st.z0(5, (b4 >> 3) & 1);
            st.z0(0, (b4 >> 2) & 1);
            st.z0(108, (b5 >> 7) & 1);
            st.z0(109, (b5 >> 6) & 1);
            st.z0(110, (b5 >> 5) & 1);
            st.z0(111, (b5 >> 4) & 1);
            st.z0(112, (b5 >> 3) & 1);
            st.z0(113, b6);
            return;
        }
        if (b3 == 11) {
            st.z0(107, (bArr[i2 + 3] & 255) | ((bArr[i2 + 2] << 8) & 65280));
            return;
        }
        if (b3 == 28) {
            if ((bArr[i2 + 2] & 255) == 1) {
                u0.d.C2(1);
            } else {
                u0.d.C2(0);
            }
            u0.d.R2(b3(bArr[i2 + 3] & 255));
            int i7 = i2 + 4;
            u0.d.S2(b3(bArr[i7] & 255));
            u0.d.T2(b3(bArr[i7] & 255));
            u0.d.U2(b3(bArr[i2 + 5] & 255));
            return;
        }
        if (b3 == 32) {
            byte b7 = bArr[i2 + 2];
            byte b8 = bArr[i2 + 3];
            if (pt.a()) {
                this.f8532c = b7 & 255;
                int i8 = 0;
                while (true) {
                    iArr = this.f8534e;
                    if (i8 >= iArr.length) {
                        break;
                    }
                    int i9 = this.f8532c;
                    if (i9 == iArr[i8][0]) {
                        if (i9 == 0) {
                            break;
                        }
                        this.f8531b = i8;
                        break;
                    }
                    i8++;
                }
                if ((b8 & 255) != 0) {
                    if (i8 >= iArr.length || (b2 = this.f8536g) != 0) {
                        return;
                    }
                    this.f8536g = (byte) (b2 + 1);
                    l0.b0.l0(iArr[i8][1], 0);
                    l0.b0.a(this.f8537h);
                    return;
                }
                int i10 = this.f8531b;
                if (i10 < iArr.length && i10 != 255) {
                    l0.b0.l0(iArr[i10][1], 1);
                    l0.b0.o0(this.f8537h);
                    this.f8536g = (byte) 0;
                }
                this.f8531b = 255;
                return;
            }
            return;
        }
        if (b3 == 50) {
            byte b9 = bArr[i2 + 2];
            byte b10 = bArr[i2 + 3];
            byte b11 = bArr[i2 + 4];
            byte b12 = bArr[i2 + 5];
            byte b13 = bArr[i2 + 6];
            byte b14 = bArr[i2 + 7];
            byte b15 = bArr[i2 + 8];
            byte b16 = bArr[i2 + 9];
            st.z0(99, (b9 >> 7) & 1);
            st.z0(102, ((b9 << 8) & 65280) | (b10 & 255));
            st.z0(103, ((b11 << 8) & 65280) | (b12 & 255));
            st.z0(104, ((b14 << 8) & 65280) | (b13 & 255));
            st.z0(105, (b16 & 255) | ((b15 << 8) & 65280));
            return;
        }
        if (b3 == 53) {
            if (pt.a()) {
                u0.d.R2(a3(bArr[i2 + 2] & 255));
                u0.d.S2(a3(bArr[i2 + 3] & 255));
                u0.d.T2(a3(bArr[i2 + 4] & 255));
                u0.d.U2(a3(bArr[i2 + 5] & 255));
                return;
            }
            return;
        }
        if (b3 == 1) {
            byte b17 = bArr[i2 + 2];
            byte b18 = bArr[i2 + 3];
            if (pt.f9195c == 2) {
                this.f8532c = (b17 & 255) | 128;
                int i11 = 0;
                while (true) {
                    iArr2 = this.f8535f;
                    if (i11 >= iArr2.length) {
                        break;
                    }
                    int i12 = this.f8532c;
                    if (i12 == iArr2[i11][0]) {
                        if (i12 == 0) {
                            break;
                        }
                        this.f8531b = i11;
                        break;
                    }
                    i11++;
                }
                int i13 = b18 & 255;
                if (i13 == 1) {
                    if (i11 < iArr2.length) {
                        l0.b0.l0(iArr2[i11][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i13 != 0 || i11 > iArr2.length) {
                        return;
                    }
                    l0.b0.l0(iArr2[this.f8531b][1], 1);
                    return;
                }
            }
            return;
        }
        if (b3 != 2) {
            return;
        }
        byte b19 = bArr[i2 + 2];
        byte b20 = bArr[i2 + 3];
        if (pt.a()) {
            this.f8532c = b19 & 255;
            int i14 = 0;
            while (true) {
                iArr4 = this.f8534e;
                if (i14 >= iArr4.length) {
                    break;
                }
                int i15 = this.f8532c;
                if (i15 == iArr4[i14][0]) {
                    if (i15 == 0) {
                        break;
                    }
                    this.f8531b = i14;
                    break;
                }
                i14++;
            }
            int i16 = b20 & 255;
            if (i16 == 1) {
                if (i14 < iArr4.length) {
                    l0.b0.l0(iArr4[i14][1], 0);
                    return;
                }
                return;
            } else {
                if (i16 == 0) {
                    int i17 = this.f8531b;
                    if (i17 < iArr4.length && i17 != 255) {
                        l0.b0.l0(iArr4[i17][1], 1);
                    }
                    this.f8531b = 255;
                    return;
                }
                return;
            }
        }
        if (pt.f9195c == 2) {
            this.f8532c = b19 & 255;
            int i18 = 0;
            while (true) {
                iArr3 = this.f8535f;
                if (i18 >= iArr3.length) {
                    break;
                }
                int i19 = this.f8532c;
                if (i19 == iArr3[i18][0]) {
                    if (i19 == 0) {
                        break;
                    }
                    this.f8531b = i18;
                    break;
                }
                i18++;
            }
            switch (this.f8532c) {
                case 48:
                    for (int i20 = 0; i20 < (b20 & 255); i20++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                    break;
                case 49:
                    for (int i21 = 0; i21 < (b20 & 255); i21++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    break;
                case 50:
                    for (int i22 = 0; i22 < (b20 & 255); i22++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                    break;
                case 51:
                    for (int i23 = 0; i23 < (b20 & 255); i23++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                    break;
                default:
                    int i24 = b20 & 255;
                    if (i24 == 1) {
                        if (i18 < iArr3.length) {
                            l0.b0.l0(iArr3[i18][1], 0);
                        }
                    } else if (i24 == 0) {
                        int i25 = this.f8531b;
                        if (i25 < iArr3.length && i25 != 255) {
                            l0.b0.l0(iArr3[i25][1], 1);
                        }
                        this.f8531b = 255;
                    }
                    break;
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 115) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 1 && T2(iArr, 1)) {
            z.k.s(227, 129, 1, iArr[0]);
        }
    }

    public final int a3(int i2) {
        if (i2 == 0) {
            return 15;
        }
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 3;
        }
        if (i2 != 3) {
            return i2 != 4 ? 15 : 9;
        }
        return 6;
    }

    public final int b3(int i2) {
        if (i2 == 1) {
            return 9;
        }
        if (i2 == 2) {
            return 6;
        }
        if (i2 != 3) {
            return i2 != 4 ? 15 : 0;
        }
        return 3;
    }
}
