package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class b4 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3592c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f3593d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, -1}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, 13}, new int[]{8, 4}, new int[]{9, 3}, new int[]{10, 5}, new int[]{11, 2}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f3594e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f3595f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f3596g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(b4.this.f3596g);
            b4.this.f3594e = (byte) 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b4 b4Var = b4.this;
            byte b2 = (byte) (b4Var.f3594e - 1);
            b4Var.f3594e = b2;
            if (b2 > 0) {
                z.k.s(227, 2, 36, 6, 0);
            } else {
                l0.b0.p0(b4Var.f3596g);
                b4.this.f3594e = (byte) 5;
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
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        if (pt.a()) {
            st.A(l0.g0.f13093e);
            y0.g.f18089d.a(l0.g0.f13096h, 0);
            y0.g.f18090e.a(l0.g0.f13096h, 0);
            w0.e.f17810a.a(l0.g0.f13093e, 1);
            w0.e.f17814e.a(l0.g0.f13093e, 1);
            u0.c.f17381m.a(this.f3595f, 1);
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
        if (b2 == 114 && pt.a()) {
            st.i(bArr[i2 + 7], bArr[i2 + 6], true, 540);
            this.f3592c = bArr[i2 + 4] & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f3593d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f3592c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f3591b = i4;
                    break;
                }
                i4++;
            }
            if (this.f3592c != 0) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                }
            } else {
                int i6 = this.f3591b;
                if (i6 < iArr.length && i6 != 255) {
                    l0.b0.l0(iArr[i6][1], 1);
                }
                this.f3591b = 255;
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(l0.g0.f13093e);
        y0.g.f18089d.d(l0.g0.f13096h);
        y0.g.f18090e.d(l0.g0.f13096h);
        w0.e.f17810a.d(l0.g0.f13093e);
        w0.e.f17814e.d(l0.g0.f13093e);
        u0.c.f17381m.d(this.f3595f);
        l0.b0.p0(this.f3596g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 106) {
            return;
        }
        y.e.a(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 2, 173, iArr[0], iArr[1]);
    }
}
