package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class ck extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4145c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4146d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, -1}, new int[]{7, -1}, new int[]{8, 4}, new int[]{9, 3}, new int[]{10, 5}, new int[]{11, 2}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4147e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f4148f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4149g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f4150h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f4151i = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18050i == 1 || y0.f.C0 == 0) {
                z.k.s(227, 14, 145, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
            } else {
                z.k.s(227, 14, 145, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ck.this.f4151i);
            ck.this.f4149g = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ck ckVar = ck.this;
            int i2 = ckVar.f4149g - 1;
            ckVar.f4149g = i2;
            if (i2 <= 0) {
                l0.b0.p0(ckVar.f4151i);
                ck.this.f4149g = 5;
            } else if (ckVar.f4147e == 1 && u0.b.f17301a0 == 1) {
                z.k.s(227, 14, 145, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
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
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(this.f4150h, 1);
        y0.g.f18090e.a(this.f4148f, 0);
        y0.g.f18089d.a(this.f4148f, 0);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 17) {
            if (b2 != 18) {
                return;
            }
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
            return;
        }
        this.f4147e = (bArr[i2 + 2] >> 7) & 1;
        this.f4145c = bArr[i2 + 4] & 255;
        int i4 = 0;
        while (true) {
            iArr = this.f4146d;
            if (i4 >= iArr.length) {
                break;
            }
            int i5 = this.f4145c;
            if (i5 == iArr[i4][0]) {
                if (i5 == 0) {
                    break;
                }
                this.f4144b = i4;
                break;
            }
            i4++;
        }
        int i6 = this.f4145c;
        if (i6 != 5) {
            if (i6 == 0 || (bArr[i2 + 5] & 255) == 0) {
                int i7 = this.f4144b;
                if (i7 != 255 && (bArr[i2 + 5] & 255) == 0) {
                    l0.b0.l0(iArr[i7][1], 1);
                }
                this.f4144b = 255;
            } else if (i4 < iArr.length) {
                l0.b0.l0(iArr[i4][1], 0);
            }
        } else if ((bArr[i2 + 5] & 255) == 1) {
            int i8 = h0.c.E;
            if (i8 == 3 || i8 == 5) {
                l0.b0.l0(26, 0);
                l0.b0.l0(26, 1);
            } else {
                l0.b0.l0(18, 0);
                l0.b0.l0(18, 1);
            }
        }
        st.i(bArr[i2 + 9] & 255, bArr[i2 + 8] & 255, true, 540);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f4150h);
        l0.b0.p0(this.f4151i);
        y0.g.f18090e.d(this.f4148f);
        y0.g.f18089d.d(this.f4148f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 7) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
