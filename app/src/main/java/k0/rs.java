package k0;

import android.opengl.GLES10;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class rs extends nt {
    public static int A = 0;
    public static int B = 0;
    public static int C = 0;
    public static int D = 0;
    public static int E = 20;
    public static int F = 36;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f10002z = 255;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10008g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10003b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10004c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10005d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10006e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10007f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10009h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[][] f10010i = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 1}, new int[]{10, 26}, new int[]{11, 13}, new int[]{12, 6}, new int[]{14, 34}, new int[]{15, 35}, new int[]{16, 32}, new int[]{17, 33}, new int[]{18, 29}, new int[]{51, -1}, new int[]{52, 24}, new int[]{53, 22}, new int[]{54, 53}, new int[]{55, 5}, new int[]{56, 38}, new int[]{57, 18}, new int[]{61, 56}, new int[]{63, 0}, new int[]{72, 29}, new int[]{73, 32}, new int[]{74, 33}, new int[]{75, 34}, new int[]{76, 35}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10011j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10012k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f10013l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f10014m = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f10015n = new c();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public o1.g0 f10016o = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f10017p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f10018q = 7;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f10019r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f10020s = 15;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f10021t = 10;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f10022u = 11;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f10023v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f10024w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Runnable f10025x = new d();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f10026y = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            DateFormat.is24HourFormat(App.c());
            byte b2 = (byte) time.hour;
            byte b3 = (byte) time.minute;
            st.z0(107, b2);
            st.z0(108, b3);
            rs rsVar = rs.this;
            int i2 = rsVar.f10012k + 1;
            rsVar.f10012k = i2;
            if (i2 >= 2) {
                rsVar.f10012k = 0;
            }
            st.z0(109, rsVar.f10012k);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1 || o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                z.k.s(227, 144, 1, 53);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = rs.f10002z;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13 && rs.f10002z == 13 && rs.D == 0) {
                    y0.h.u0(rs.F);
                }
                rs.f10002z = u0.b.D;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(rs.this.f10026y);
            rs.this.f10024w = 5;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            rs rsVar = rs.this;
            int i2 = rsVar.f10024w - 1;
            rsVar.f10024w = i2;
            if (i2 <= 0) {
                l0.b0.p0(rsVar.f10026y);
                rs.this.f10024w = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                rs rsVar2 = rs.this;
                rsVar2.m3(rsVar2.f10016o.b(1, 0));
                rs rsVar3 = rs.this;
                rsVar3.k3(rsVar3.f10016o.b(15, 0));
                rs rsVar4 = rs.this;
                rsVar4.j3(rsVar4.f10016o.b(10, 20));
                rs rsVar5 = rs.this;
                rsVar5.h3(rsVar5.f10016o.b(11, 36));
                if (o1.u.S(a.b.Q) || u0.b.D == 13) {
                    return;
                }
                a.f.p().t(LogType.CANBUS, "HandlerSound.volSrcCmd 3333333  = " + rs.F + "----DataMain.sAppId = " + u0.b.D);
                if (rs.D == 0) {
                    y0.h.u0(rs.F);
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
        this.f10016o.a();
        u0.c.f17381m.a(this.f10025x, 1);
        u0.c.f17369a.a(this.f10015n, 1);
        st.z(this.f10013l);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8835l = 1;
        otVar.f8832i = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
        st.y(this.f10014m);
        this.f8513a.f8832i = 1;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        }
        if (b2 == 53) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], true, GLES10.GL_AMBIENT);
            return;
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f10009h = b3 & 255;
                int i4 = 0;
                while (true) {
                    iArr = this.f10010i;
                    if (i4 < iArr.length) {
                        int i5 = this.f10009h;
                        if (i5 != iArr[i4][0]) {
                            i4++;
                        } else if (i5 != 0) {
                            this.f10008g = i4;
                        }
                    }
                }
                int i6 = this.f10009h;
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 6) {
                            if (i6 != 55) {
                                int i7 = b4 & 255;
                                if (i7 != 1) {
                                    if (i7 == 0) {
                                        int i8 = this.f10008g;
                                        if (i8 < iArr.length && i8 != 255) {
                                            l0.b0.l0(iArr[i8][1], 1);
                                        }
                                        this.f10008g = 255;
                                    }
                                } else if (i4 < iArr.length) {
                                    l0.b0.l0(iArr[i4][1], 0);
                                }
                                break;
                            } else if (pt.f9191a != 7995848) {
                                if ((b4 & 255) == 1) {
                                    l0.b0.l0(5, 0);
                                    l0.b0.l0(5, 1);
                                }
                                break;
                            } else {
                                int i9 = b4 & 255;
                                if (this.f10011j != i9) {
                                    this.f10011j = i9;
                                    if (i9 == 2) {
                                        if (!o1.u.S(a.b.Q)) {
                                            if (!o1.u.S(a.b.Q)) {
                                                o1.u.z();
                                            }
                                            break;
                                        } else if (this.f10003b == 0 && this.f10004c == 0) {
                                            l0.b0.l0(6, 0);
                                            l0.b0.l0(6, 1);
                                            break;
                                        }
                                    }
                                }
                            }
                        } else if (D == 1 && (b4 & 255) == 1) {
                            l0.b0.l0(12, 0);
                            l0.b0.l0(12, 1);
                            break;
                        }
                    } else if (D == 1 && (b4 & 255) == 1) {
                        l0.b0.l0(8, 0);
                        l0.b0.l0(8, 1);
                        break;
                    }
                } else if (D == 1 && (b4 & 255) == 1) {
                    l0.b0.l0(7, 0);
                    l0.b0.l0(7, 1);
                    break;
                }
                break;
            case 33:
                int i10 = bArr[i2 + 2] & 255;
                int i11 = bArr[i2 + 3] & 255;
                int i12 = bArr[i2 + 4] & 255;
                int i13 = i2 + 5;
                int i14 = bArr[i13] & 255;
                int i15 = bArr[i2 + 6] & 255;
                int i16 = bArr[i2 + 7] & 255;
                byte b5 = bArr[i2 + 8];
                st.z0(10, (i10 >> 7) & 1);
                st.z0(11, (i10 >> 6) & 1);
                st.z0(12, (i10 >> 5) & 1);
                st.z0(13, (i10 >> 3) & 1);
                st.z0(62, (i10 >> 2) & 1);
                st.z0(15, (i10 >> 1) & 1);
                st.z0(16, (i10 >> 0) & 1);
                st.z0(18, (i11 >> 7) & 1);
                st.z0(19, (i11 >> 6) & 1);
                st.z0(20, (i11 >> 5) & 1);
                st.z0(76, (i11 >> 4) & 1);
                st.z0(21, i11 & 15);
                int i17 = (i15 >> 6) & 1;
                st.z0(37, i17);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i12 = bArr[i13] & 255;
                    i14 = bArr[i13] & 255;
                }
                if (i12 == 0) {
                    st.z0(27, -2);
                } else if (i12 == 127) {
                    st.z0(27, -3);
                } else if (i12 < 31 || i12 > 59) {
                    st.z0(27, -1);
                } else if (i17 == 1) {
                    st.z0(27, (i12 * 10) + i.a.Theme_findOnPagePreviousDrawable);
                } else {
                    st.z0(27, i12 * 5);
                }
                if (i14 == 0) {
                    st.z0(28, -2);
                } else if (i14 == 127) {
                    st.z0(28, -3);
                } else if (i14 < 31 || i14 > 59) {
                    st.z0(28, -1);
                } else if (i17 == 1) {
                    st.z0(28, (i14 * 10) + i.a.Theme_findOnPagePreviousDrawable);
                } else {
                    st.z0(28, i14 * 5);
                }
                st.z0(67, (i15 >> 0) & 1);
                st.z0(65, (i15 >> 3) & 1);
                if (i16 == 0) {
                    st.z0(40, -2);
                } else if (i16 == 127) {
                    st.z0(40, -3);
                } else if (i16 < 31 || i16 > 59) {
                    st.z0(40, -1);
                } else if (i17 == 1) {
                    st.z0(40, (i16 * 10) + i.a.Theme_findOnPagePreviousDrawable);
                } else {
                    st.z0(40, i16 * 5);
                }
                int i18 = i2 + 9;
                st.z0(29, (bArr[i18] >> 0) & 3);
                st.z0(30, (bArr[i18] >> 2) & 3);
                st.z0(31, (bArr[i18] >> 4) & 3);
                st.z0(32, (bArr[i18] >> 6) & 3);
                break;
            case 34:
                u0.d.R2(l0.c0.x1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.x1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.x1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.x1(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i19 = i2 + 2;
                int i20 = bArr[i19] & 255;
                int i21 = i2 + 3;
                int i22 = bArr[i21] & 255;
                int i23 = i2 + 4;
                int i24 = bArr[i23] & 255;
                int i25 = i2 + 5;
                int i26 = bArr[i25] & 255;
                if (u0.b.f17342o == 0) {
                    if (l0.c0.f13057g != i20 || l0.c0.f13058h != i22 || l0.c0.f13059i != i24 || l0.c0.f13060j != i26) {
                        if (i20 != 0 || i22 != 0 || i24 != 0 || i26 != 0) {
                            u0.d.C2(1);
                        } else if (u0.b.f17345p == 1) {
                            l0.c0.f13061k = 2;
                            l0.b0.b(l0.c0.f13062l);
                        }
                    }
                    l0.c0.f13057g = i20;
                    l0.c0.f13058h = i22;
                    l0.c0.f13059i = i24;
                    l0.c0.f13060j = i26;
                }
                l0.c0.f13057g = i20;
                l0.c0.f13058h = i22;
                l0.c0.f13059i = i24;
                l0.c0.f13060j = i26;
                u0.d.D2(l0.c0.x1(bArr[i19] & 255));
                u0.d.E2(l0.c0.x1(bArr[i21] & 255));
                u0.d.F2(l0.c0.x1(bArr[i23] & 255));
                u0.d.G2(l0.c0.x1(bArr[i25] & 255));
                break;
            case 36:
                byte b6 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (b6 >> 6) & 1);
                    st.z0(1, (b6 >> 7) & 1);
                } else {
                    st.z0(2, (b6 >> 7) & 1);
                    st.z0(1, (b6 >> 6) & 1);
                }
                st.z0(4, (b6 >> 5) & 1);
                st.z0(3, (b6 >> 4) & 1);
                st.z0(5, (b6 >> 3) & 1);
                st.z0(0, (b6 >> 2) & 1);
                int i27 = i2 + 3;
                if (this.f10003b != ((bArr[i27] >> 0) & 1) || this.f10004c != ((bArr[i27] >> 4) & 1)) {
                    int i28 = (bArr[i27] >> 0) & 1;
                    this.f10003b = i28;
                    int i29 = (bArr[i27] >> 4) & 1;
                    this.f10004c = i29;
                    if (u0.b.f17352r0 == 0) {
                        if (i28 == 1 || i29 == 1) {
                            if (!o1.u.a0()) {
                                st.z0(98, 1);
                                SystemProperties.set("persist.lesc.video.ignore", "true");
                                a.i.a0(200L);
                                this.f10006e = true;
                                o1.u.z();
                            }
                            u0.d.C2(0);
                            float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                            this.f10007f = y0.f.f18032c;
                            y0.h.t0((int) f2);
                        } else if (i28 == 0 && i29 == 0) {
                            y0.h.t0(this.f10007f);
                            if (this.f10006e && o1.u.a0()) {
                                l0.b0.l0(6, 0);
                                l0.b0.l0(6, 1);
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                            }
                            this.f10006e = false;
                        }
                    }
                }
                if (C != 1) {
                    int i30 = i2 + 6;
                    l0.c0.a((bArr[i30] >> 2) & 1, (bArr[i30] >> 3) & 1, 0);
                } else if (pt.W != 0) {
                    int i31 = i2 + 6;
                    if (this.f10023v != ((bArr[i31] >> 3) & 1)) {
                        int i32 = (bArr[i31] >> 3) & 1;
                        this.f10023v = i32;
                        if (i32 != 1) {
                            if (this.f10006e && o1.u.a0()) {
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                                st.z0(98, 0);
                            }
                            this.f10006e = false;
                        } else if (!o1.u.a0()) {
                            st.z0(98, 1);
                            SystemProperties.set("persist.lesc.video.ignore", "true");
                            a.i.a0(200L);
                            this.f10006e = true;
                            o1.u.z();
                        }
                    }
                } else {
                    int i33 = i2 + 6;
                    if (this.f10023v != ((bArr[i33] >> 2) & 1)) {
                        int i34 = (bArr[i33] >> 2) & 1;
                        this.f10023v = i34;
                        if (i34 != 1) {
                            if (this.f10006e && o1.u.a0()) {
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                                st.z0(98, 0);
                            }
                            this.f10006e = false;
                        } else if (!o1.u.a0()) {
                            st.z0(98, 1);
                            SystemProperties.set("persist.lesc.video.ignore", "true");
                            a.i.a0(200L);
                            this.f10006e = true;
                            o1.u.z();
                        }
                    }
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f10016o.j();
        u0.c.f17381m.d(this.f10025x);
        l0.b0.p0(this.f10026y);
        u0.c.f17369a.d(this.f10015n);
        st.p0(this.f10014m);
        st.q0(this.f10013l);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 110) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            if (i2 == 1) {
                z.k.s(227, 167, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                return;
            } else {
                if (i2 == 2 && iArr != null && iArr.length > 0) {
                    m3(iArr[0]);
                    return;
                }
                return;
            }
        }
        int i3 = iArr[0] & 255;
        if (i3 == 181) {
            if (iArr[1] == 1 && !SystemProperties.getBoolean("persist.lesc.video.ignore", false) && D == 0) {
                y0.h.u0(E);
            }
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
        }
        if (i3 == 247) {
            k3(iArr[1]);
            return;
        }
        switch (i3) {
            case 252:
                h3(iArr[1]);
                break;
            case i.a.Theme_dialogTitleDecorLayout /* 253 */:
                j3(iArr[1]);
                break;
            case 254:
                l3(iArr[1]);
                break;
            case 255:
                i3(iArr[1]);
                break;
            default:
                z.k.s(227, 198, 2, iArr[0], iArr[1]);
                break;
        }
    }

    public final void h3(int i2) {
        st.z0(106, i2);
        F = i2;
        int iB = this.f10016o.b(11, 36);
        int i3 = F;
        if (iB != i3) {
            this.f10016o.g(11, i3);
        }
    }

    public final void i3(int i2) {
        st.z0(99, i2);
        A = i2;
        z.k.s(227, 168, 5, i2, 0, 0, 0, 0);
        int iB = this.f10016o.b(2, 0);
        int i3 = A;
        if (iB != i3) {
            this.f10016o.g(2, i3);
        }
    }

    public final void j3(int i2) {
        st.z0(105, i2);
        E = i2;
        int iB = this.f10016o.b(10, 20);
        int i3 = E;
        if (iB != i3) {
            this.f10016o.g(10, i3);
        }
    }

    public final void k3(int i2) {
        st.z0(102, i2);
        D = i2;
        int iB = this.f10016o.b(15, 0);
        int i3 = D;
        if (iB != i3) {
            this.f10016o.g(15, i3);
        }
    }

    public final void l3(int i2) {
        st.z0(100, i2);
        B = i2;
        z.k.s(227, 198, 2, 182, i2);
        int iB = this.f10016o.b(7, 0);
        int i3 = B;
        if (iB != i3) {
            this.f10016o.g(7, i3);
        }
    }

    public final void m3(int i2) {
        C = i2;
        st.z0(101, i2);
        int iB = this.f10016o.b(1, 0);
        int i3 = C;
        if (iB != i3) {
            this.f10016o.g(1, i3);
        }
    }
}
