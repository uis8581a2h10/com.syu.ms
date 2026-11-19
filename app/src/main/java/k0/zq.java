package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class zq extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12992c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12993d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12994e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f12995f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f12996g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f12997h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f12998i = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f12999j = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zq zqVar = zq.this;
            int i2 = zqVar.f12994e;
            if (i2 > 0) {
                zqVar.f12994e = i2 - 1;
            }
            if (zqVar.f12994e == 0) {
                l0.c0.E();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.B0();
            zq.this.f12994e = 4;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(zq.this.f12999j);
            zq.this.f12997h = (byte) 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zq zqVar = zq.this;
            byte b2 = (byte) (zqVar.f12997h - 1);
            zqVar.f12997h = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(zqVar.f12999j);
                zq.this.f12997h = (byte) 5;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        st.A(this.f12995f);
        y0.g.f18089d.a(this.f12996g, 1);
        y0.g.f18090e.a(this.f12996g, 1);
        w0.e.f17810a.a(this.f12995f, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 32) {
            if (b2 == 38) {
                st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, false, 11016);
                return;
            }
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            if (b2 != 65) {
                if (b2 == 125 && (bArr[i2 + 2] & 255) == 1) {
                    int i4 = i2 + 3;
                    l0.c0.a((bArr[i4] >> 3) & 1, (bArr[i4] >> 4) & 1, 0);
                    o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i4] & 255}, null, null);
                    return;
                }
                return;
            }
            if (bArr[i2 + 2] != 1) {
                return;
            }
            byte b3 = bArr[i2 + 3];
            st.z0(5, (b3 >> 4) & 1);
            st.z0(4, (b3 >> 3) & 1);
            st.z0(3, (b3 >> 2) & 1);
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 1) & 1);
                st.z0(2, (b3 >> 0) & 1);
                return;
            } else {
                st.z0(1, (b3 >> 0) & 1);
                st.z0(2, (b3 >> 1) & 1);
                return;
            }
        }
        if (pt.a()) {
            byte b4 = bArr[i2 + 2];
            byte b5 = bArr[i2 + 3];
            this.f12992c = b4 & 255;
            int i5 = 0;
            while (true) {
                iArr = this.f12993d;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = this.f12992c;
                if (i6 == iArr[i5][0]) {
                    if (i6 == 0) {
                        break;
                    }
                    this.f12991b = i5;
                    break;
                }
                i5++;
            }
            if (this.f12992c != 5) {
                int i7 = b5 & 255;
                if (i7 == 1) {
                    if (i5 < iArr.length) {
                        l0.b0.l0(iArr[i5][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i7 == 0) {
                        int i8 = this.f12991b;
                        if (i8 < iArr.length && i8 != 255) {
                            l0.b0.l0(iArr[i8][1], 1);
                        }
                        this.f12991b = 255;
                        return;
                    }
                    return;
                }
            }
            if ((b5 & 255) == 1) {
                int i9 = h0.c.E;
                if (i9 != 3) {
                    if (i9 == 4) {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                        return;
                    } else if (i9 != 5) {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                        return;
                    }
                }
                l0.b0.l0(26, 0);
                l0.b0.l0(26, 1);
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f12995f);
        y0.g.f18089d.d(this.f12996g);
        y0.g.f18090e.d(this.f12996g);
        w0.e.f17810a.d(this.f12995f);
        u0.c.f17381m.d(this.f12998i);
        l0.b0.p0(this.f12999j);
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
