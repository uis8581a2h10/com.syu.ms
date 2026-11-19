package k0;

import android.media.MediaPlayer;
import android.net.dhcp.DhcpPacket;
import android.os.Process;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class m0 extends nt {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f7762s = 10;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f7763t = -2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f7764u = -2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f7765v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f7766w;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7774i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o1.g0 f7767b = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7768c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7769d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7770e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7771f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7772g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f7773h = {CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR, 100, 120, 200, 300, 400, 500, CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR, 700, 800, MediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR, 1000};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7775j = 255;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[][] f7776k = {new int[]{1, 7}, new int[]{2, 8}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 2}, new int[]{12, -1}};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte f7777l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f7778m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7779n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f7780o = new b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f7781p = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f7782q = new d();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f7783r = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m0 m0Var = m0.this;
            byte b2 = (byte) (m0Var.f7777l + 1);
            m0Var.f7777l = b2;
            if (b2 > 5) {
                l0.b0.o0(m0Var.f7778m);
                m0.this.f7777l = (byte) 0;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m0 m0Var = m0.this;
            m0Var.i3(m0Var.f7767b.b(5, 0));
            l0.b0.b(m0.this.f7781p);
            m0.this.f7779n = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m0 m0Var = m0.this;
            int i2 = m0Var.f7779n - 1;
            m0Var.f7779n = i2;
            if (i2 <= 0) {
                l0.b0.p0(m0Var.f7781p);
                m0.this.f7779n = 5;
            } else if (u0.b.f17301a0 == 1) {
                z.k.s(227, 2, 36, 66, 2);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            st.z0(1021, u0.b.Z);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 10, -53, 0, (byte) time.hour, (byte) time.minute, 0, 0, DateFormat.is24HourFormat(App.c()) ? 1 : 0, 0, 0, 0, 0);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f7767b.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 0;
        otVar.f8829f = 1;
        otVar.f8831h = 0;
        otVar.f8838o = 0;
        f3(this.f7767b.b(1, f7762s), u0.b.f17361w);
        j3(this.f7767b.b(2, f7763t));
        h3(this.f7767b.b(3, f7764u));
        g3(this.f7767b.b(4, 5));
        st.A(this.f7783r);
        if (pt.f9195c == 2) {
            u0.c.f17377i.a(this.f7782q, 1);
        }
        u0.c.f17381m.a(this.f7780o, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int[][] iArr;
        int i8 = i2 + 1;
        byte b2 = bArr[i8];
        if (b2 == -24) {
            st.z0(130, bArr[i2 + 2] & 255);
            st.z0(132, bArr[i2 + 3] & 255);
            st.z0(131, bArr[i2 + 4] & 255);
            st.z0(135, bArr[i2 + 5] & 1);
            return;
        }
        if (b2 == -23) {
            st.z0(Process.MEDIA_UID, (bArr[i2 + 3] & 255) - 1);
            st.z0(133, bArr[i2 + 4] & 255);
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        int i9 = 10;
        if (b2 == 49) {
            byte b3 = bArr[i2 + 2];
            st.z0(10, (b3 >> 6) & 1);
            st.z0(13, (b3 >> 3) & 1);
            st.z0(62, (b3 >> 2) & 1);
            st.z0(11, (b3 >> 0) & 1);
            int[] iArr2 = new int[1];
            iArr2[0] = (bArr[i2 + 3] & 16) == 0 ? 0 : 1;
            st.z0(12, iArr2);
            switch (bArr[i2 + 6]) {
                case 2:
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    i7 = 1;
                    break;
                case 3:
                    i7 = 0;
                    i4 = 0;
                    i6 = 0;
                    i5 = 1;
                    break;
                case 4:
                    i4 = 0;
                    i6 = 0;
                    i7 = 1;
                    i5 = 1;
                    break;
                case 5:
                    i7 = 0;
                    i6 = 0;
                    i4 = 1;
                    i5 = i4;
                    break;
                case 6:
                    i7 = 0;
                    i5 = 0;
                    i6 = 0;
                    i4 = 1;
                    break;
                case 7:
                    i5 = 0;
                    i6 = 0;
                    i7 = 1;
                    i4 = 1;
                    break;
                case 8:
                    i7 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 1;
                    break;
                case 9:
                default:
                    i7 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    break;
                case 10:
                    i6 = 0;
                    i7 = 1;
                    i4 = 1;
                    i5 = i4;
                    break;
            }
            st.z0(18, i7);
            st.z0(19, i4);
            st.z0(20, i5);
            st.z0(16, i6);
            int i10 = bArr[i2 + 7] & 255;
            st.z0(21, i10 <= 7 ? i10 : 7);
            int i11 = i2 + 8;
            int i12 = bArr[i11] & 255;
            int i13 = i2 + 9;
            int i14 = bArr[i13] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i12 = bArr[i13] & 255;
                i14 = bArr[i11] & 255;
            }
            if (i12 == 254) {
                st.z0(27, -2);
            } else if (i12 == 255) {
                st.z0(27, -3);
            } else {
                st.z0(27, i12 & 255);
            }
            if (i14 == 254) {
                st.z0(28, -2);
                return;
            } else if (i14 == 255) {
                st.z0(28, -3);
                return;
            } else {
                st.z0(28, i14 & 255);
                return;
            }
        }
        if (b2 == 65) {
            if (pt.a()) {
                u0.d.R2(a3(bArr[i2 + 2] & 255));
                u0.d.S2(a3(bArr[i2 + 3] & 255));
                u0.d.T2(a3(bArr[i2 + 4] & 255));
                u0.d.U2(a3(bArr[i2 + 5] & 255));
                return;
            }
            return;
        }
        if (b2 == 101) {
            int i15 = i2 + 3;
            st.z0(122, (bArr[i15] >> 6) & 1);
            st.z0(123, (bArr[i15] >> 4) & 3);
            return;
        }
        if (b2 == 117) {
            int i16 = i2 + 3;
            st.z0(127, (bArr[i16] >> 4) & 1);
            st.z0(128, (bArr[i16] >> 2) & 3);
            st.z0(126, bArr[i16] & 3);
            return;
        }
        if (b2 != 17) {
            if (b2 == 18) {
                byte b4 = bArr[i8 + 3];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b4 >> 6) & 1);
                    st.z0(2, (b4 >> 7) & 1);
                } else {
                    st.z0(1, (b4 >> 7) & 1);
                    st.z0(2, (b4 >> 6) & 1);
                }
                st.z0(3, (b4 >> 5) & 1);
                st.z0(4, (b4 >> 4) & 1);
                st.z0(5, (b4 >> 3) & 1);
                st.z0(0, (b4 >> 2) & 1);
                st.z0(118, (b4 >> 1) & 1);
                st.z0(119, (b4 >> 0) & 1);
                st.z0(120, bArr[i8 + 4] & 255);
                return;
            }
            if (b2 != 22) {
                if (b2 == 23) {
                    st.z0(110, ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 8) | (bArr[i2 + 4] & 255));
                    st.z0(111, ((bArr[i2 + 5] & 255) << 8) | (bArr[i2 + 6] & 255));
                    st.z0(112, ((bArr[i2 + 7] & 255) << 16) | ((bArr[i2 + 8] & 255) << 8) | (bArr[i2 + 9] & 255));
                    st.z0(113, ((bArr[i2 + 10] & 255) << 8) | (bArr[i2 + 11] & 255));
                    st.z0(114, ((bArr[i2 + 12] & 255) << 16) | ((bArr[i2 + 13] & 255) << 8) | (bArr[i2 + 14] & 255));
                    st.z0(115, (bArr[i2 + 16] & 255) | ((bArr[i2 + 15] & 255) << 8));
                    return;
                }
                if (b2 != 103) {
                    if (b2 != 104) {
                        return;
                    }
                    st.z0(116, bArr[i2 + 3] & DhcpPacket.DHCP_DOMAIN_NAME);
                    return;
                } else {
                    int i17 = i2 + 3;
                    st.z0(124, (bArr[i17] >> 2) & 3);
                    st.z0(125, bArr[i17] & 3);
                    return;
                }
            }
            st.z0(98, bArr[i2 + 2] & 255);
            st.z0(99, ((bArr[i2 + 3] & 255) << 8) | (bArr[i2 + 4] & 255));
            st.z0(100, ((bArr[i2 + 5] & 255) << 8) | (bArr[i2 + 6] & 255));
            st.z0(101, ((bArr[i2 + 7] & 255) << 8) | (bArr[i2 + 8] & 255));
            st.z0(102, ((bArr[i2 + 9] & 255) << 16) | ((bArr[i2 + 10] & 255) << 8) | (bArr[i2 + 11] & 255));
            st.z0(103, ((bArr[i2 + 12] & 255) << 8) | (bArr[i2 + 13] & 255));
            byte b5 = bArr[i2 + 14];
            st.z0(104, b5 & 3 & 255);
            st.z0(105, (b5 >> 2) & 3 & 255);
            st.z0(106, (b5 >> 4) & 3 & 255);
            st.z0(107, (b5 >> 6) & 1 & 255);
            st.z0(108, (b5 >> 7) & 1 & 255);
            int i18 = bArr[i2 + 15] & 255;
            if (i18 < 0) {
                i9 = 0;
            } else if (i18 <= 10) {
                i9 = i18;
            }
            st.z0(109, this.f7773h[i9]);
            return;
        }
        st.z0(121, bArr[i8 + 2] & 255);
        int i19 = i2 + 4;
        byte b6 = bArr[i19];
        int i20 = n0.k4.f16508b;
        if (i20 != 32 && i20 != 5 && i20 != 61 && b6 == 12) {
            if (o1.u.Y0().equals("com.syu.canbus")) {
                o1.u.k();
            } else {
                o1.u.v();
            }
        }
        if (pt.a()) {
            if (pt.f9195c == 2) {
                st.z0(1021, (bArr[i2 + 2] >> 2) & 1);
            }
            st.l(bArr[i2 + 9], bArr[i2 + 8], true, 500);
            byte b7 = bArr[i19];
            byte b8 = bArr[i2 + 5];
            this.f7775j = b7 & 255;
            int i21 = 0;
            while (true) {
                iArr = this.f7776k;
                if (i21 >= iArr.length) {
                    break;
                }
                int i22 = this.f7775j;
                if (i22 == iArr[i21][0]) {
                    if (i22 == 0) {
                        break;
                    }
                    this.f7774i = i21;
                    break;
                }
                i21++;
            }
            int i23 = b8 & 255;
            if (i23 == 0) {
                int i24 = this.f7774i;
                if (i24 < iArr.length && i24 != 255) {
                    l0.b0.l0(iArr[i24][1], 1);
                    l0.b0.o0(this.f7778m);
                    this.f7777l = (byte) 0;
                }
                this.f7774i = 255;
                return;
            }
            if (i21 < iArr.length) {
                if (this.f7775j != 6) {
                    byte b9 = this.f7777l;
                    if (b9 == 0) {
                        this.f7777l = (byte) (b9 + 1);
                        l0.b0.l0(iArr[i21][1], 0);
                        l0.b0.a(this.f7778m);
                        return;
                    }
                    return;
                }
                if (i23 == 1) {
                    int i25 = h0.c.E;
                    if (i25 == 3 || i25 == 4 || i25 == 5) {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    } else {
                        l0.b0.l0(6, 0);
                        l0.b0.l0(6, 1);
                    }
                }
                this.f7774i = 255;
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f7767b.j();
        st.r0(this.f7783r);
        u0.c.f17377i.d(this.f7782q);
        u0.c.f17381m.d(this.f7780o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 136) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 1005) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            iArr[0] = iArr[0] + 1;
            if (iArr[0] < 1) {
                iArr[0] = 1;
            } else if (iArr[0] > 3) {
                iArr[0] = 3;
            }
            g3(iArr[0] + 3);
        }
        switch (i2) {
            case 1:
                z.k.s(227, 2, 106, 3, iArr[0]);
                break;
            case 2:
                z.k.s(227, 2, 106, 4, iArr[0]);
                break;
            case 3:
                z.k.s(227, 2, 108, 1, iArr[0]);
                break;
            case 4:
                z.k.s(227, 2, 108, 2, iArr[0]);
                break;
            case 5:
                z.k.s(227, 2, 109, 1, iArr[0]);
                break;
            case 6:
                z.k.s(227, 2, 122, 1, iArr[0]);
                break;
            case 7:
                z.k.s(227, 2, 122, 2, iArr[0]);
                break;
            case 8:
                z.k.s(227, 2, 122, 3, iArr[0]);
                break;
            case 9:
                z.k.s(227, 2, 27, (iArr[0] >> 8) & 255, iArr[0] & 255);
                break;
            case 10:
                z.k.s(227, 2, 110, (iArr[0] >> 8) & 255, iArr[0] & 255);
                break;
            case 11:
                if (e3(iArr, 1)) {
                    if (iArr[0] == -1) {
                        f7762s++;
                    } else {
                        f7762s--;
                    }
                    int i3 = f7762s;
                    if (i3 >= 10) {
                        f7762s = 10;
                    } else if (i3 <= 0) {
                        f7762s = 0;
                    }
                    f3(f7762s, u0.b.f17361w);
                }
                break;
            case 12:
                if (e3(iArr, 1)) {
                    if (iArr[0] == -1) {
                        f7764u++;
                    } else {
                        f7764u--;
                    }
                    int i4 = f7764u;
                    if (i4 >= 10) {
                        f7764u = 10;
                    } else if (i4 <= 0) {
                        f7764u = 0;
                    }
                    h3(f7764u);
                }
                break;
            case 13:
                if (e3(iArr, 1)) {
                    if (iArr[0] == -1) {
                        f7763t++;
                    } else {
                        f7763t--;
                    }
                    int i5 = f7763t;
                    if (i5 >= 10) {
                        f7763t = 10;
                    } else if (i5 <= 0) {
                        f7763t = 0;
                    }
                    j3(f7763t);
                }
                break;
            case 14:
                z.k.s(227, 2, 75, 4, iArr[0]);
                break;
            case 15:
                if (iArr != null && iArr.length > 1) {
                    z.k.s(227, 2, i.a.Theme_actionModeFindDrawable, iArr[0], iArr[1]);
                    break;
                }
                break;
            case 16:
                if (e3(iArr, 1)) {
                    i3(iArr[0]);
                }
                break;
            case 17:
                z.k.s(227, 2, 154, 1, iArr[0]);
                break;
        }
    }

    public final int a3(int i2) {
        if (i2 == 0) {
            return 15;
        }
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 3;
        }
        if (i2 != 3) {
            return i2 != 4 ? 15 : 9;
        }
        return 6;
    }

    public final boolean e3(int[] iArr, int i2) {
        return iArr != null && iArr.length >= i2;
    }

    public final void f3(int i2, int i3) {
        f7762s = i2;
        k3(i.a.Theme_actionModeFindDrawable, 1, 255 - (((i3 == 1 ? 15 : 10) - i2) * 14));
        int iB = this.f7767b.b(1, 10);
        int i4 = f7762s;
        if (iB != i4) {
            this.f7767b.g(1, i4);
        }
    }

    public final void g3(int i2) {
        f7766w = i2;
        z.k.s(227, 2, -14, (byte) i2, -1);
        int iB = this.f7767b.b(4, 0);
        int i3 = f7766w;
        if (iB != i3) {
            this.f7767b.g(4, i3);
        }
    }

    public final void h3(int i2) {
        f7764u = i2;
        k3(i.a.Theme_actionModeFindDrawable, 3, i2);
        int iB = this.f7767b.b(3, -2);
        int i3 = f7764u;
        if (iB != i3) {
            this.f7767b.g(3, i3);
        }
    }

    public final void i3(int i2) {
        f7765v = i2;
        st.z0(135, i2);
        k3(i.a.Theme_actionModeFindDrawable, 16, f7765v);
        int iB = this.f7767b.b(5, 0);
        int i3 = f7765v;
        if (iB != i3) {
            this.f7767b.g(5, i3);
        }
    }

    public final void j3(int i2) {
        f7763t = i2;
        k3(i.a.Theme_actionModeFindDrawable, 2, i2);
        int iB = this.f7767b.b(2, -2);
        int i3 = f7763t;
        if (iB != i3) {
            this.f7767b.g(2, i3);
        }
    }

    public final void k3(int i2, int i3, int i4) {
        z.k.s(227, 2, (byte) i2, (byte) i3, (byte) i4);
    }
}
