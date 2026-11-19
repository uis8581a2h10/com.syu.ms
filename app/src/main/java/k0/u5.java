package k0;

import android.content.pm.PackageManager;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class u5 extends nt {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int[] f10902j = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int[] f10903k = new int[2];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int[] f10904l = new int[2];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int[] f10905m = new int[2];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f10906n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f10907o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f10908p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f10909q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f10910r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f10911s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f10912t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f10913u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f10914v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f10915w;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10918d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f10916b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f10917c = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10919e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f10920f = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f10921g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f10922h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f10923i = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.w();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.z0();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, -110, 3, !DateFormat.is24HourFormat(App.c()) ? 1 : 0, (byte) time.hour, (byte) time.minute);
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
        otVar.f8838o = 0;
        st.A(this.f10923i);
        if (pt.a()) {
            y0.g.f18089d.a(this.f10922h, 1);
            y0.g.f18090e.a(this.f10922h, 1);
            w0.e.f17810a.a(this.f10921g, 1);
            w0.e.f17814e.a(this.f10921g, 1);
            u0.c.f17369a.a(this.f10921g, 1);
            u0.c.f17388t.a(this.f10921g, 1);
            u0.c.f17387s.a(this.f10921g, 1);
            l0.b0.b(this.f10921g);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 1) {
            if (pt.a()) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f10919e = b3 & 255;
                int i4 = 0;
                while (true) {
                    iArr = this.f10920f;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    int i5 = this.f10919e;
                    if (i5 == iArr[i4][0]) {
                        if (i5 == 0) {
                            break;
                        }
                        this.f10918d = i4;
                        break;
                    }
                    i4++;
                }
                if ((b4 & 255) != 0) {
                    if (i4 < iArr.length) {
                        l0.b0.l0(iArr[i4][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i4 <= iArr.length) {
                        l0.b0.l0(iArr[this.f10918d][1], 1);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 == 2) {
            byte b5 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b5 >> 6) & 1);
                st.z0(2, (b5 >> 7) & 1);
            } else {
                st.z0(1, (b5 >> 7) & 1);
                st.z0(2, (b5 >> 6) & 1);
            }
            st.z0(3, (b5 >> 5) & 1);
            st.z0(4, (b5 >> 4) & 1);
            st.z0(5, (b5 >> 3) & 1);
            st.z0(0, (b5 >> 2) & 1);
            return;
        }
        if (b2 == 3) {
            if ((bArr[i2 + 2] & 128) != 0) {
                o1.u.v();
                return;
            }
            return;
        }
        if (b2 != 4) {
            return;
        }
        int i6 = i2 + 2;
        f10906n = bArr[i6] & 255;
        int i7 = i2 + 3;
        f10907o = bArr[i7] & 255;
        int i8 = i2 + 9;
        f10908p = bArr[i8] & 255;
        int i9 = i2 + 10;
        f10909q = bArr[i9] & 255;
        int i10 = i2 + 8;
        f10910r = bArr[i10] & 255;
        int i11 = i2 + 7;
        f10911s = bArr[i11] & 255;
        int i12 = i2 + 6;
        f10912t = bArr[i12] & 255;
        int i13 = i2 + 13;
        f10913u = bArr[i13] & 255;
        int i14 = i2 + 12;
        f10914v = bArr[i14] & 255;
        int i15 = i2 + 11;
        f10915w = bArr[i15] & 255;
        st.z0(7, bArr[i7]);
        st.z0(8, bArr[i6]);
        st.z0(9, bArr[i2 + 4]);
        int[] iArr2 = {(st.c(bArr[i10]) * 60) + st.c(bArr[i8]), st.c(bArr[i9])};
        f10902j = iArr2;
        st.D0(10, iArr2, f10904l);
        f10904l = f10902j;
        int[] iArr3 = {(st.c(bArr[i12]) * 100) + st.c(bArr[i11]), (st.c(bArr[i14]) * 100) + st.c(bArr[i13])};
        f10903k = iArr3;
        st.D0(11, iArr3, f10905m);
        f10905m = f10903k;
        st.z0(12, st.c(bArr[i15]));
    }

    @Override // k0.nt
    public void W2() {
        if (pt.a()) {
            y0.g.f18089d.d(this.f10922h);
            y0.g.f18090e.d(this.f10922h);
            w0.e.f17810a.d(this.f10921g);
            w0.e.f17814e.d(this.f10921g);
            u0.c.f17369a.d(this.f10921g);
            u0.c.f17388t.d(this.f10921g);
            u0.c.f17387s.d(this.f10921g);
            l0.b0.p0(this.f10921g);
        }
        st.r0(this.f10923i);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 13) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 1 && iArr != null && iArr.length > 0) {
            if (iArr[0] >= 0 && iArr[0] <= 9) {
                z.k.s(227, -112, 2, (byte) iArr[0], 1);
                z.k.s(227, -112, 2, (byte) iArr[0], 0);
                return;
            }
            if (iArr[0] == 10) {
                byte[] bArr = {3, 4, 5, 9};
                byte b2 = this.f10916b;
                if (b2 < 4) {
                    this.f10916b = (byte) (b2 + 1);
                } else {
                    this.f10916b = (byte) 0;
                }
                z.k.s(227, PackageManager.INSTALL_FAILED_USER_RESTRICTED, 2, 1, bArr[this.f10916b]);
                return;
            }
            if (iArr[0] == 11) {
                byte b3 = this.f10917c;
                if (b3 < 8) {
                    this.f10917c = (byte) (b3 + 1);
                } else {
                    this.f10917c = (byte) 6;
                }
                z.k.s(227, PackageManager.INSTALL_FAILED_USER_RESTRICTED, 2, 1, this.f10917c);
            }
        }
    }
}
