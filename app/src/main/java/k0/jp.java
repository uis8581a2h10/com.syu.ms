package k0;

import android.media.videoeditor.MediaProperties;
import android.os.SystemProperties;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class jp extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6958c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f6959d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 12}, new int[]{6, 2}, new int[]{7, 18}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6960e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f6961f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f6962g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(jp.this.f6962g);
            jp.this.f6960e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            jp jpVar = jp.this;
            int i2 = jpVar.f6960e - 1;
            jpVar.f6960e = i2;
            if (i2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(jpVar.f6962g);
                jp.this.f6960e = 5;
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
        otVar.f8832i = 0;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        if (pt.f9195c == 192) {
            otVar.f8831h = 2;
        } else {
            otVar.f8831h = 0;
        }
        u0.c.f17381m.a(this.f6961f, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 32) {
            if (b2 == 34) {
                int i4 = bArr[i2 + 2] & 255;
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (i4 >> 6) & 1);
                    st.z0(2, (i4 >> 7) & 1);
                } else {
                    st.z0(1, (i4 >> 7) & 1);
                    st.z0(2, (i4 >> 6) & 1);
                }
                st.z0(3, (i4 >> 5) & 1);
                st.z0(4, (i4 >> 4) & 1);
                st.z0(5, (i4 >> 3) & 1);
                st.z0(0, (i4 >> 2) & 1);
                return;
            }
            if (b2 == 127) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            if (b2 == 48) {
                st.i(bArr[i2 + 3] & 255, bArr[i2 + 2] & 255, false, 5445);
                return;
            } else {
                if (b2 != 49) {
                    return;
                }
                if (bArr[i2 + 2] != 0) {
                    st.a(1);
                    return;
                } else {
                    st.a(0);
                    return;
                }
            }
        }
        byte b3 = bArr[i2 + 2];
        byte b4 = bArr[i2 + 3];
        this.f6958c = b3 & 255;
        int i5 = 0;
        while (true) {
            iArr = this.f6959d;
            if (i5 >= iArr.length) {
                break;
            }
            int i6 = this.f6958c;
            if (i6 == iArr[i5][0]) {
                if (i6 == 0) {
                    break;
                }
                this.f6957b = i5;
                break;
            }
            i5++;
        }
        int i7 = b4 & 255;
        if (i7 == 1) {
            if (i5 < iArr.length) {
                l0.b0.l0(iArr[i5][1], 0);
            }
        } else if (i7 == 0) {
            int i8 = this.f6957b;
            if (i8 < iArr.length && i8 != 255) {
                l0.b0.l0(iArr[i8][1], 1);
            }
            this.f6957b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f6961f);
        l0.b0.p0(this.f6962g);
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
        if (i2 == 1003) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (u0.b.f17342o == 1) {
                z.k.s(227, -91, 1, 0);
                return;
            } else {
                z.k.s(227, -91, 1, 1);
                return;
            }
        }
        if (i2 == 1029 && T2(iArr, 2)) {
            int iW = (iArr[1] * 1280) / a.f.w();
            int i3 = (iArr[2] * MediaProperties.HEIGHT_720) / a.f.i();
            a.f.p().t(LogType.CANBUS, " touch_x = " + iW + "touch_y ==" + i3 + " ObjApp.getHeight()" + a.f.i());
            if (iArr[0] == 0) {
                z.k.s(227, 164, 5, 1, (iW >> 8) & 255, iW & 255, (i3 >> 8) & 255, i3 & 255);
            } else if (iArr[0] == 1) {
                z.k.s(227, 164, 5, 0, (iW >> 8) & 255, iW & 255, (i3 >> 8) & 255, i3 & 255);
            }
        }
    }
}
