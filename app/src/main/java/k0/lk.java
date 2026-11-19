package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class lk extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7631b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7634e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7632c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7633d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{5, 18}, new int[]{12, 2}, new int[]{13, 3}, new int[]{14, 4}, new int[]{23, 1}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7635f = 255;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f7636g = {new int[]{2, 3}, new int[]{3, 4}, new int[]{9, 12}, new int[]{16, 16}, new int[]{36, 54}, new int[]{43, 5}, new int[]{51, 24}, new int[]{91, 25}, new int[]{92, 64}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7637h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7638i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f7639j = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            lk lkVar = lk.this;
            lkVar.f7637h = 0;
            lkVar.f7638i = 0;
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        z.k.s(227, 2, 38, 38, 9);
        z.k.s(227, 3, 106, 5, 1, 0);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(this.f7639j, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int[][] iArr;
        int[][] iArr2;
        int i7;
        byte b2 = bArr[i2 + 1];
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 49) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            byte b5 = bArr[i2 + 4];
            byte b6 = bArr[i2 + 5];
            byte b7 = bArr[i2 + 6];
            byte b8 = bArr[i2 + 7];
            byte b9 = bArr[i2 + 8];
            st.z0(10, (b3 >> 6) & 1);
            st.z0(42, (b3 >> 4) & 1);
            st.z0(11, (b4 >> 6) & 1);
            st.z0(12, (b4 >> 4) & 1);
            st.z0(16, (b5 >> 5) & 1);
            st.z0(65, (b5 >> 4) & 1);
            int i8 = b7 & 255;
            if (i8 == 3) {
                i4 = 0;
                i5 = 0;
                i6 = 1;
            } else if (i8 != 12) {
                if (i8 == 5) {
                    i4 = 0;
                    i5 = 1;
                } else if (i8 != 6) {
                    i4 = 0;
                    i5 = 0;
                } else {
                    i4 = 0;
                    i6 = 0;
                    i5 = 1;
                }
                i6 = i5;
            } else {
                i5 = 0;
                i4 = 1;
                i6 = 1;
            }
            st.z0(18, i4);
            st.z0(19, i5);
            st.z0(20, i6);
            st.z0(21, b8 & 255);
            int i9 = b9 & 255;
            if (b9 == -2) {
                st.z0(27, -2);
                return;
            } else if (b9 == -1) {
                st.z0(27, -3);
                return;
            } else {
                st.z0(27, i9);
                return;
            }
        }
        if (b2 == 65) {
            u0.d.R2(l0.h0.s(bArr[i2 + 2] & 255));
            u0.d.S2(l0.h0.s(bArr[i2 + 3] & 255));
            u0.d.T2(l0.h0.s(bArr[i2 + 4] & 255));
            u0.d.U2(l0.h0.s(bArr[i2 + 5] & 255));
            u0.d.D2(l0.h0.r(bArr[i2 + 6] & 255));
            u0.d.G2(l0.h0.r(bArr[i2 + 9] & 255));
            return;
        }
        if (b2 == 17) {
            this.f7632c = bArr[i2 + 4] & 255;
            int i10 = 0;
            while (true) {
                iArr = this.f7633d;
                if (i10 >= iArr.length) {
                    break;
                }
                int i11 = this.f7632c;
                if (i11 == iArr[i10][0]) {
                    if (i11 == 0) {
                        break;
                    }
                    this.f7631b = i10;
                    break;
                }
                i10++;
            }
            if (this.f7632c == 0 || (bArr[i2 + 5] & 255) == 0) {
                int i12 = this.f7631b;
                if (i12 != 255 && (bArr[i2 + 5] & 255) == 0) {
                    l0.b0.l0(iArr[i12][1], 1);
                }
                this.f7631b = 255;
            } else if (i10 < iArr.length) {
                l0.b0.l0(iArr[i10][1], 0);
            }
            st.i(bArr[i2 + 9], bArr[i2 + 8], true, 540);
            return;
        }
        if (b2 == 18) {
            byte b10 = bArr[i2 + 4];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b10 >> 6) & 1);
                st.z0(2, (b10 >> 7) & 1);
            } else {
                st.z0(1, (b10 >> 7) & 1);
                st.z0(2, (b10 >> 6) & 1);
            }
            st.z0(3, (b10 >> 5) & 1);
            st.z0(4, (b10 >> 4) & 1);
            st.z0(5, (b10 >> 3) & 1);
            st.z0(0, (b10 >> 2) & 1);
            return;
        }
        if (b2 == 33) {
            int i13 = bArr[i2 + 2] & 255;
            int i14 = bArr[i2 + 3] & 255;
            this.f7635f = i13 & 255;
            int i15 = 0;
            while (true) {
                iArr2 = this.f7636g;
                if (i15 >= iArr2.length) {
                    break;
                }
                int i16 = this.f7635f;
                if (i16 == iArr2[i15][0]) {
                    if (i16 == 0) {
                        break;
                    }
                    this.f7634e = i15;
                    break;
                }
                i15++;
            }
            int i17 = i14 & 255;
            if (i17 == 1) {
                if (i15 < iArr2.length) {
                    l0.b0.l0(iArr2[i15][1], 0);
                    return;
                }
                return;
            } else {
                if (i17 != 0 || i15 > iArr2.length) {
                    return;
                }
                l0.b0.l0(iArr2[this.f7634e][1], 1);
                return;
            }
        }
        if (b2 != 34) {
            return;
        }
        byte b11 = bArr[i2 + 2];
        byte b12 = bArr[i2 + 3];
        if (b11 != 1) {
            if (b11 == 2 && b12 != (i7 = this.f7638i)) {
                if (b12 > i7) {
                    for (int i18 = 0; i18 < b12 - this.f7638i; i18++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                } else if (b12 < i7) {
                    for (int i19 = 0; i19 < this.f7638i - b12; i19++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                }
                this.f7638i = b12;
                return;
            }
            return;
        }
        int i20 = this.f7637h;
        if (b12 != i20) {
            if (b12 > i20) {
                for (int i21 = 0; i21 < b12 - this.f7637h; i21++) {
                    l0.b0.l0(7, 0);
                }
                l0.b0.l0(7, 1);
            } else if (b12 < i20) {
                for (int i22 = 0; i22 < this.f7637h - b12; i22++) {
                    l0.b0.l0(8, 0);
                }
                l0.b0.l0(8, 1);
            }
            this.f7637h = b12;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f7639j);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 97) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
