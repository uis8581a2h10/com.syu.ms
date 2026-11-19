package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class kp extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7324c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7325d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{6, 12}, new int[]{7, 18}, new int[]{8, 18}, new int[]{9, 26}, new int[]{10, 34}, new int[]{11, 35}, new int[]{13, 29}, new int[]{25, 13}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7326e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f7327f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f7328g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(kp.this.f7328g);
            kp.this.f7326e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kp kpVar = kp.this;
            int i2 = kpVar.f7326e - 1;
            kpVar.f7326e = i2;
            if (i2 <= 0) {
                l0.b0.p0(kpVar.f7328g);
                kp.this.f7326e = 5;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 255, 1, 127);
                }
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f7327f, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8832i = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 2) {
            if (b2 != 6) {
                if (b2 == 10) {
                    st.j(bArr[i2 + 3], bArr[i2 + 4], (bArr[i2 + 2] & 1) != 1 ? 1 : 0, 480);
                    return;
                } else {
                    if (b2 != 127) {
                        return;
                    }
                    st.M(new String(bArr, i2 + 2, i3 - 2));
                    return;
                }
            }
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (b3 >> 6) & 1);
                st.z0(1, (b3 >> 7) & 1);
            } else {
                st.z0(2, (b3 >> 7) & 1);
                st.z0(1, (b3 >> 6) & 1);
            }
            st.z0(4, (b3 >> 5) & 1);
            st.z0(3, (b3 >> 4) & 1);
            st.z0(5, (b3 >> 3) & 1);
            return;
        }
        byte b4 = bArr[i2 + 2];
        byte b5 = bArr[i2 + 3];
        this.f7324c = b4 & 255;
        int i4 = 0;
        while (true) {
            iArr = this.f7325d;
            if (i4 >= iArr.length) {
                break;
            }
            int i5 = this.f7324c;
            if (i5 == iArr[i4][0]) {
                if (i5 == 0) {
                    break;
                }
                this.f7323b = i4;
                break;
            }
            i4++;
        }
        int i6 = b5 & 255;
        if (i6 == 1) {
            if (i4 < iArr.length) {
                l0.b0.l0(iArr[i4][1], 0);
            }
        } else if (i6 == 0) {
            int i7 = this.f7323b;
            if (i7 < iArr.length && i7 != 255) {
                l0.b0.l0(iArr[i7][1], 1);
            }
            this.f7323b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f7327f);
        l0.b0.p0(this.f7328g);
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
