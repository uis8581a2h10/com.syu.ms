package k0;

import android.net.ProxyProperties;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class ys extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12726b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12727c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f12728d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f12729e = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ys ysVar = ys.this;
            ysVar.f12727c = 10;
            l0.b0.b(ysVar.f12729e);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ys ysVar = ys.this;
            int i2 = ysVar.f12727c - 1;
            ysVar.f12727c = i2;
            if (i2 <= 0) {
                l0.b0.p0(ysVar.f12729e);
                ys.this.f12727c = 10;
                return;
            }
            if (i2 > 5 || u0.b.f17301a0 != 1) {
                return;
            }
            if (i2 % 4 == 0) {
                z.k.s(227, i.a.Theme_actionModeShareDrawable, 1, 113);
            }
            if (ys.this.f12727c % 4 == 1) {
                z.k.s(227, i.a.Theme_actionModeShareDrawable, 1, 35);
            }
            if (ys.this.f12727c % 4 == 2) {
                z.k.s(227, i.a.Theme_actionModeShareDrawable, 1, 48);
            }
            if (ys.this.f12727c % 4 == 3) {
                z.k.s(227, i.a.Theme_actionModeShareDrawable, 1, 49);
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f12728d, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 0;
        otVar.f8835l = 1;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 == 35) {
            int i4 = i2 + 2;
            st.z0(7, (bArr[i4] >> 2) & 1);
            st.z0(8, (bArr[i4] >> 3) & 1);
            st.z0(9, (bArr[i4] >> 4) & 15);
            int i5 = i2 + 3;
            st.z0(10, bArr[i5] & 255);
            st.m(bArr[i2 + 4] & 255, 0, 128, true, 127);
            int i6 = bArr[i2 + 5] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i6 >> 0) & 1);
                st.z0(1, (i6 >> 1) & 1);
            } else {
                st.z0(2, (i6 >> 1) & 1);
                st.z0(1, (i6 >> 0) & 1);
            }
            st.z0(4, (i6 >> 3) & 1);
            st.z0(3, (i6 >> 2) & 1);
            st.z0(5, (i6 >> 4) & 1);
            st.z0(0, (i6 >> 5) & 1);
            st.z0(11, (i6 >> 6) & 1);
            int i7 = (i6 >> 7) & 1;
            st.z0(12, i7);
            if (this.f12726b != i7) {
                this.f12726b = i7;
                if (i7 == 1) {
                    if (!o1.u.T(a.b.X)) {
                        o1.u.f(a.b.Y);
                    }
                } else if (o1.u.T(a.b.X)) {
                    o1.u.k();
                }
            }
            st.z0(13, 15 & (bArr[i2 + 6] >> 0));
            l0.c0.b((bArr[i5] >> 1) & 1, (bArr[i5] >> 0) & 1, 0);
            st.z0(26, (bArr[i2 + 7] >> 0) & 255);
            return;
        }
        if (b2 != 113) {
            if (b2 == 48) {
                st.z0(14, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
                st.z0(15, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                st.z0(16, bArr[i2 + 6] & 255);
                st.z0(17, (bArr[i2 + 8] & 255) | ((bArr[i2 + 7] << 8) & 65280));
                return;
            }
            if (b2 != 49) {
                return;
            }
            st.z0(18, bArr[i2 + 2] & 255);
            st.z0(19, bArr[i2 + 3] & 255);
            st.z0(20, bArr[i2 + 4] & 255);
            st.z0(21, bArr[i2 + 5] & 255);
            st.z0(22, bArr[i2 + 6] & 255);
            st.z0(23, bArr[i2 + 7] & 255);
            st.z0(24, bArr[i2 + 8] & 255);
            st.z0(25, bArr[i2 + 9] & 255);
            return;
        }
        st.M(((ProxyProperties.LOCAL_EXCL_LIST + ((int) bArr[i2 + 2]) + ProxyProperties.LOCAL_EXCL_LIST + ((int) bArr[i2 + 3])) + "_20" + ((int) bArr[i2 + 4]) + "_" + ((int) bArr[i2 + 5]) + "_" + ((int) bArr[i2 + 6])) + "_V" + ((int) bArr[i2 + 7]) + ProxyProperties.LOCAL_EXCL_LIST + ((int) bArr[i2 + 8]) + ProxyProperties.LOCAL_EXCL_LIST + ((int) bArr[i2 + 9]));
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f12728d);
        l0.b0.p0(this.f12729e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 27) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
