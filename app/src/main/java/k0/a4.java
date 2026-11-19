package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class a4 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3146c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f3147d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, -1}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, 13}, new int[]{8, 4}, new int[]{9, 3}, new int[]{10, 5}, new int[]{11, 2}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f3148e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f3149f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f3150g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(a4.this.f3150g);
            a4.this.f3148e = (byte) 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a4 a4Var = a4.this;
            byte b2 = (byte) (a4Var.f3148e - 1);
            a4Var.f3148e = b2;
            if (b2 > 0) {
                z.k.s(227, 2, 36, 5, 0);
            } else {
                l0.b0.p0(a4Var.f3150g);
                a4.this.f3148e = (byte) 5;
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
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8838o = 1;
        otVar.f8828e = 1;
        if (pt.a()) {
            st.A(l0.g0.f13094f);
            w0.e.f17810a.a(l0.g0.f13094f, 1);
            w0.e.f17814e.a(l0.g0.f13094f, 1);
            u0.c.f17387s.a(l0.g0.f13094f, 1);
            u0.c.f17381m.a(this.f3149f, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == -90) {
            st.z0(100, bArr[i2 + 2] & 255);
            st.z0(101, bArr[i2 + 3] & 255);
            st.z0(102, bArr[i2 + 4] & 255);
            st.z0(103, bArr[i2 + 5] & 255);
            st.z0(104, bArr[i2 + 6] & 255);
            st.z0(105, bArr[i2 + 7] & 255);
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 18) {
            byte b3 = bArr[i2 + 4];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            } else {
                st.z0(1, (b3 >> 7) & 1);
                st.z0(2, (b3 >> 6) & 1);
            }
            st.z0(3, (b3 >> 5) & 1);
            st.z0(4, (b3 >> 4) & 1);
            st.z0(5, (b3 >> 3) & 1);
            st.z0(0, (b3 >> 2) & 1);
            return;
        }
        if (b2 == 50) {
            int i4 = i2 + 4;
            int i5 = i2 + 5;
            st.z0(99, ((bArr[i4] << 8) & 65280) | (bArr[i5] & 255));
            st.z0(1032, ((bArr[i4] << 8) & 65280) | (bArr[i5] & 255));
            st.z0(98, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] << 8) & 65280));
            return;
        }
        if (b2 == 114 && pt.a()) {
            st.i(bArr[i2 + 7], bArr[i2 + 6], true, 540);
            this.f3146c = bArr[i2 + 4] & 255;
            int i6 = 0;
            while (true) {
                iArr = this.f3147d;
                if (i6 >= iArr.length) {
                    break;
                }
                int i7 = this.f3146c;
                if (i7 == iArr[i6][0]) {
                    if (i7 == 0) {
                        break;
                    }
                    this.f3145b = i6;
                    break;
                }
                i6++;
            }
            if (this.f3146c != 0) {
                if (i6 < iArr.length) {
                    l0.b0.l0(iArr[i6][1], 0);
                }
            } else {
                int i8 = this.f3145b;
                if (i8 < iArr.length && i8 != 255) {
                    l0.b0.l0(iArr[i8][1], 1);
                }
                this.f3145b = 255;
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(l0.g0.f13094f);
        w0.e.f17810a.d(l0.g0.f13094f);
        w0.e.f17814e.d(l0.g0.f13094f);
        u0.c.f17387s.d(l0.g0.f13094f);
        u0.c.f17381m.d(this.f3149f);
        l0.b0.p0(this.f3150g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 106) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 2, 173, iArr[0], iArr[1]);
    }
}
