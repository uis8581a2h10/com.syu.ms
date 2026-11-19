package k0;

import android.os.SystemProperties;
import android.text.Spanned;

/* JADX INFO: loaded from: classes2.dex */
public class wr extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11852c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11853d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{6, 12}, new int[]{7, 18}, new int[]{8, 18}, new int[]{9, 26}, new int[]{10, 34}, new int[]{11, 35}, new int[]{13, 29}, new int[]{25, 13}, new int[]{27, 5}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f11854e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11855f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f11856g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f11857h = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.H();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(wr.this.f11857h);
            wr.this.f11855f = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            wr wrVar = wr.this;
            int i2 = wrVar.f11855f - 1;
            wrVar.f11855f = i2;
            if (i2 <= 0) {
                l0.b0.p0(wrVar.f11857h);
                wr.this.f11855f = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 255, 1, 53);
                z.k.s(227, 255, 1, 55);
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
        otVar.f8832i = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8840q = 0;
        u0.c.f17381m.a(this.f11856g, 1);
        w0.e.f17810a.a(this.f11854e, 1);
        w0.e.f17814e.a(this.f11854e, 1);
        u0.c.f17387s.a(this.f11854e, 1);
        u0.c.f17369a.a(this.f11854e, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 2) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f11852c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f11853d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f11852c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f11851b = i4;
                    break;
                }
                i4++;
            }
            int i6 = b4 & 255;
            if (i6 == 1) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                    return;
                }
                return;
            } else {
                if (i6 == 0) {
                    int i7 = this.f11851b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f11851b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 10) {
            st.j(bArr[i2 + 3], bArr[i2 + 4], (bArr[i2 + 2] & 1) != 1 ? 1 : 0, 480);
            return;
        }
        if (b2 == 53) {
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                int i8 = i2 + 2;
                l0.c0.b((bArr[i8] >> 5) & 1, (bArr[i8] >> 4) & 1, 0);
            } else {
                int i9 = i2 + 2;
                l0.c0.a((bArr[i9] >> 5) & 1, (bArr[i9] >> 4) & 1, 0);
            }
            st.z0(7, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(8, ((bArr[i2 + 9] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 11] & 255));
            st.z0(9, (bArr[i2 + 12] >> 7) & 1);
            return;
        }
        if (b2 == 55) {
            st.z0(10, bArr[i2 + 2] & 255);
            st.z0(11, bArr[i2 + 3] & 255);
            st.z0(12, bArr[i2 + 4] & 255);
            st.z0(13, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255));
            st.z0(14, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
            st.z0(15, bArr[i2 + 9] & 255);
            st.z0(16, bArr[i2 + 10] & 255);
            st.z0(17, bArr[i2 + 11] & 255);
            st.z0(18, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 13] & 255));
            st.z0(19, (255 & bArr[i2 + 15]) | ((bArr[i2 + 14] << 8) & 65280));
            int i10 = i2 + 16;
            st.z0(20, (bArr[i10] >> 7) & 1);
            st.z0(21, (bArr[i10] >> 5) & 3);
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 4) {
            u0.d.R2(l0.c0.b1(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.b1(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.b1(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.b1(bArr[i2 + 5] & 255));
            return;
        }
        if (b2 != 5) {
            if (b2 != 6) {
                return;
            }
            byte b5 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (b5 >> 6) & 1);
                st.z0(1, (b5 >> 7) & 1);
            } else {
                st.z0(2, (b5 >> 7) & 1);
                st.z0(1, (b5 >> 6) & 1);
            }
            st.z0(4, (b5 >> 5) & 1);
            st.z0(3, (b5 >> 4) & 1);
            st.z0(5, (b5 >> 3) & 1);
            st.z0(0, (b5 >> 2) & 1);
            return;
        }
        int i11 = i2 + 2;
        int i12 = bArr[i11] & 255;
        int i13 = i2 + 3;
        int i14 = bArr[i13] & 255;
        int i15 = i2 + 4;
        int i16 = bArr[i15] & 255;
        int i17 = i2 + 5;
        int i18 = bArr[i17] & 255;
        if (i12 == 0 && i14 == 0 && i16 == 0 && i18 == 0) {
            u0.d.C2(0);
        } else if ((l0.c0.f13057g != i12 || l0.c0.f13058h != i14 || l0.c0.f13059i != i16 || l0.c0.f13060j != i18) && u0.b.f17342o == 0) {
            u0.d.C2(1);
            l0.c0.f13061k = 4;
            l0.b0.b(l0.c0.f13062l);
        }
        l0.c0.f13057g = i12;
        l0.c0.f13058h = i14;
        l0.c0.f13059i = i16;
        l0.c0.f13060j = i18;
        u0.d.D2(l0.c0.b1(bArr[i11] & 255));
        u0.d.E2(l0.c0.b1(bArr[i13] & 255));
        u0.d.F2(l0.c0.b1(bArr[i15] & 255));
        u0.d.G2(l0.c0.b1(bArr[i17] & 255));
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f11856g);
        l0.b0.p0(this.f11857h);
        w0.e.f17810a.d(this.f11854e);
        w0.e.f17814e.d(this.f11854e);
        u0.c.f17387s.d(this.f11854e);
        u0.c.f17369a.d(this.f11854e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 22) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
