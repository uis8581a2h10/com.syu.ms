package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class ef extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4791c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4792d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, 2}, new int[]{8, 13}, new int[]{16, 74}, new int[]{17, 75}, new int[]{18, 0}, new int[]{19, 3}, new int[]{20, 4}, new int[]{21, 12}, new int[]{22, 64}, new int[]{23, 2}, new int[]{24, 39}, new int[]{25, 55}, new int[]{32, 7}, new int[]{33, 8}, new int[]{34, 38}, new int[]{35, 5}, new int[]{36, 18}, new int[]{37, 21}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f4793e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f4794f = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.m();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.s0();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 1;
        otVar.f8825b = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        w0.e.f17810a.a(this.f4793e, 1);
        u0.c.f17369a.a(this.f4793e, 1);
        u0.c.f17388t.a(this.f4793e, 1);
        u0.c.f17387s.a(this.f4793e, 1);
        l0.b0.b(this.f4793e);
        y0.g.f18089d.a(this.f4794f, 1);
        y0.g.f18090e.a(this.f4794f, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 32) {
            if (b2 == 41) {
                st.m(bArr[i2 + 2], bArr[i2 + 3], 32768, false, 8374);
                return;
            }
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            if (b2 == 64) {
                int i4 = bArr[i2 + 2] & 255;
                if (i4 == 1) {
                    st.z0(8, bArr[i2 + 3] & 255);
                    return;
                } else {
                    if (i4 != 2) {
                        return;
                    }
                    st.z0(9, bArr[i2 + 3] & 255);
                    return;
                }
            }
            if (b2 == 104) {
                st.z0(1032, (bArr[i2 + 3] & 255) | ((bArr[i2 + 2] << 8) & 65280));
                return;
            }
            if (b2 == 35) {
                u0.d.R2(l0.c0.s1(bArr[i2 + 2] & 255));
                int i5 = i2 + 3;
                u0.d.S2(l0.c0.s1(bArr[i5] & 255));
                u0.d.T2(l0.c0.s1(bArr[i5] & 255));
                u0.d.U2(l0.c0.s1(bArr[i2 + 4] & 255));
                return;
            }
            if (b2 != 36) {
                return;
            }
            int i6 = bArr[i2 + 2] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i6 >> 6) & 1);
                st.z0(1, (i6 >> 7) & 1);
            } else {
                st.z0(2, (i6 >> 7) & 1);
                st.z0(1, (i6 >> 6) & 1);
            }
            st.z0(4, (i6 >> 5) & 1);
            st.z0(3, (i6 >> 4) & 1);
            st.z0(5, (i6 >> 3) & 1);
            st.z0(0, (i6 >> 2) & 1);
            return;
        }
        byte b3 = bArr[i2 + 2];
        byte b4 = bArr[i2 + 3];
        this.f4791c = b3 & 255;
        int i7 = 0;
        while (true) {
            iArr = this.f4792d;
            if (i7 >= iArr.length) {
                break;
            }
            int i8 = this.f4791c;
            if (i8 == iArr[i7][0]) {
                if (i8 == 0) {
                    break;
                }
                this.f4790b = i7;
                break;
            }
            i7++;
        }
        int i9 = this.f4791c;
        if (i9 == 32) {
            for (int i10 = 0; i10 < (b4 & 255); i10++) {
                l0.b0.l0(7, 0);
            }
            l0.b0.l0(7, 1);
            return;
        }
        if (i9 == 33) {
            for (int i11 = 0; i11 < (b4 & 255); i11++) {
                l0.b0.l0(8, 0);
            }
            l0.b0.l0(8, 1);
            return;
        }
        int i12 = b4 & 255;
        if (i12 == 1) {
            if (i7 < iArr.length) {
                l0.b0.l0(iArr[i7][1], 0);
            }
        } else if (i12 == 0) {
            int i13 = this.f4790b;
            if (i13 < iArr.length && i13 != 255) {
                l0.b0.l0(iArr[i13][1], 1);
            }
            this.f4790b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        w0.e.f17810a.d(this.f4793e);
        u0.c.f17369a.d(this.f4793e);
        u0.c.f17388t.d(this.f4793e);
        u0.c.f17387s.d(this.f4793e);
        l0.b0.p0(this.f4793e);
        y0.g.f18089d.d(this.f4794f);
        y0.g.f18090e.d(this.f4794f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 10) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0 && iArr != null && iArr.length > 0) {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
        }
    }
}
