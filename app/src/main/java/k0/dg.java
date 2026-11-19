package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class dg extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4338c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4339d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{6, 18}, new int[]{7, 26}, new int[]{14, 3}, new int[]{15, 4}, new int[]{32, 12}, new int[]{48, 29}, new int[]{49, 30}, new int[]{50, 31}, new int[]{51, 34}, new int[]{52, 35}, new int[]{53, 32}, new int[]{54, 33}, new int[]{55, 34}, new int[]{56, 35}, new int[]{57, 34}, new int[]{58, 35}, new int[]{59, 6}, new int[]{60, 5}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f4340e = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 == 0) {
                z.k.s(227, 144, 2, 0, 0);
                return;
            }
            if (!h0.c.f2498h.isEmpty() && u0.b.D == 2) {
                dg.this.b3(h0.c.f2498h);
                return;
            }
            int i2 = u0.b.D;
            if (i2 == 1) {
                z.k.s(227, 144, 2, 1, 0);
                int i3 = w0.d.f17791h;
                if (i3 - 65536 == 0 || 1 == i3 - 65536 || 2 == i3 - 65536) {
                    int i4 = w0.d.f17792i;
                    z.k.s(227, 131, 4, 0, w0.d.f17793j, (i4 >> 8) & 255, i4 & 255);
                } else {
                    int i5 = w0.d.f17792i;
                    z.k.s(227, 131, 4, 1, w0.d.f17793j, (i5 >> 8) & 255, i5 & 255);
                    return;
                }
            }
            if (i2 == 4) {
                z.k.s(227, 144, 2, 3, 0);
                if (o0.e.C == 0) {
                    return;
                }
                int i6 = o0.e.B;
                z.k.s(227, 132, 2, (i6 >> 8) & 255, i6 & 255);
                return;
            }
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    z.k.s(227, 144, 2, 3, 0);
                    if (u0.b.v3 != 0) {
                        int i7 = u0.b.u3;
                        z.k.s(227, 132, 2, (i7 >> 8) & 255, i7 & 255);
                        break;
                    }
                    break;
                default:
                    z.k.s(227, 144, 2, 7, 0);
                    break;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8832i = 0;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        st.A(this.f4340e);
        u0.c.f17381m.a(l0.c0.f13064n, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        byte b2 = bArr[i2];
        if (b2 == 2) {
            this.f4338c = bArr[i2 + 2] & 255;
            int i6 = 0;
            while (true) {
                iArr = this.f4339d;
                if (i6 >= iArr.length) {
                    break;
                }
                int i7 = this.f4338c;
                if (i7 == iArr[i6][0]) {
                    if (i7 == 0) {
                        break;
                    }
                    this.f4337b = i6;
                    break;
                }
                i6++;
            }
            if (this.f4338c == 0 || (i4 = this.f4337b) >= iArr.length) {
                return;
            }
            l0.b0.l0(iArr[i4][1], 0);
            l0.b0.l0(this.f4339d[this.f4337b][1], 1);
            return;
        }
        if (b2 == 9) {
            int i8 = i2 + 2;
            if (((bArr[i8] >> 7) & 1) == 1) {
                st.m(bArr[i8], 0, 128, true, 127);
                return;
            } else {
                st.j(bArr[i8], 0, (bArr[i8] >> 7) & 1, 127);
                return;
            }
        }
        if (b2 == 42) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            byte b5 = bArr[i2 + 4];
            byte b6 = bArr[i2 + 5];
            u0.d.D2(l0.c0.Q0(b3 & 255));
            u0.d.E2(l0.c0.Q0(b4 & 255));
            u0.d.F2(l0.c0.Q0(b5 & 255));
            u0.d.G2(l0.c0.Q0(b6 & 255));
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 4) {
            byte b7 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b7 >> 6) & 1);
                st.z0(2, (b7 >> 7) & 1);
            } else {
                st.z0(1, (b7 >> 7) & 1);
                st.z0(2, (b7 >> 6) & 1);
            }
            st.z0(3, (b7 >> 5) & 1);
            st.z0(4, (b7 >> 4) & 1);
            st.z0(5, (b7 >> 3) & 1);
            return;
        }
        if (b2 != 5) {
            return;
        }
        int i9 = bArr[i2 + 2] & 255;
        int i10 = bArr[i2 + 3] & 255;
        int i11 = bArr[i2 + 4] & 255;
        int i12 = i2 + 5;
        int i13 = bArr[i12] & 255;
        int i14 = i2 + 6;
        int i15 = bArr[i14] & 255;
        st.z0(10, (i9 >> 7) & 1);
        st.z0(11, (i9 >> 6) & 1);
        st.z0(14, (i9 >> 5) & 1);
        st.z0(13, (i9 >> 4) & 1);
        st.z0(12, 3 & (i9 >> 2));
        st.z0(65, (i9 >> 1) & 1);
        st.z0(16, (i9 >> 0) & 1);
        st.z0(15, (i10 >> 7) & 1);
        st.z0(49, (i10 >> 4) & 1);
        st.z0(21, 15 & i10);
        st.z0(49, (i11 >> 7) & 1);
        st.z0(18, (i11 >> 6) & 1);
        st.z0(20, (i11 >> 5) & 1);
        st.z0(19, (i11 >> 4) & 1);
        st.z0(37, (i11 >> 0) & 1);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i13 = bArr[i14] & 255;
            i15 = bArr[i12] & 255;
        }
        int i16 = -3;
        if (i13 != 0) {
            switch (i13) {
                case i.a.Theme_dialogTitleDecorLayout /* 253 */:
                    i5 = -3;
                    break;
                case 254:
                case 255:
                    i5 = -1;
                    break;
                default:
                    i5 = 0;
                    break;
            }
        } else {
            i5 = -2;
        }
        st.z0(27, i5);
        if (i15 != 0) {
            switch (i15) {
                case i.a.Theme_dialogTitleDecorLayout /* 253 */:
                    break;
                case 254:
                case 255:
                    i16 = -1;
                    break;
                default:
                    i16 = 0;
                    break;
            }
        } else {
            i16 = -2;
        }
        st.z0(28, i16);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        st.r0(this.f4340e);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 98) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }

    public final void b3(String str) {
        byte[] bytes = str.getBytes();
        int length = bytes.length <= 15 ? bytes.length : 15;
        int[] iArr = new int[length + 5];
        iArr[0] = -29;
        iArr[1] = -123;
        iArr[2] = ((byte) length) + 2;
        iArr[3] = 1;
        iArr[4] = length;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2 + 5] = bytes[i2];
        }
        z.k.s(iArr);
    }
}
