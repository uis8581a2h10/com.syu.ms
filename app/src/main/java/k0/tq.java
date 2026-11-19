package k0;

import android.net.ProxyProperties;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import com.syu.jni.ToolsJni;
import java.util.Locale;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class tq extends nt {
    public static int D = 255;
    public static int E = 20;
    public static int F = 36;
    public static int G = 0;
    public static int H = 1;
    public static int I = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10753e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10750b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10751c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10752d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10754f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f10755g = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{6, 12}, new int[]{7, 18}, new int[]{8, 18}, new int[]{9, 26}, new int[]{12, 5}, new int[]{13, 29}, new int[]{16, 6}, new int[]{22, 1}, new int[]{23, 2}, new int[]{24, 0}, new int[]{33, 55}, new int[]{66, 31}, new int[]{67, 30}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10756h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10757i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10758j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10759k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f10760l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f10761m = new d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f10762n = new e();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10763o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f10764p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10765q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10766r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10767s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f10768t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f10769u = 10;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f10770v = 11;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f10771w = 13;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f10772x = 15;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f10773y = 23;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public o1.g0 f10774z = new o1.g0(getClass().getSimpleName(), 32);
    public int A = 0;
    public Runnable B = new g();
    public Runnable C = new h();

    public class a implements o1.p {
        public a() {
        }

        @Override // o1.p
        public void d(Object obj) {
            tq tqVar = tq.this;
            int i2 = tqVar.f10765q;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                tqVar.f10765q = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    tqVar.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (tqVar.f10767s) {
                    tqVar.a3(false);
                }
            }
        }
    }

    public class b implements o1.p {
        public b() {
        }

        @Override // o1.p
        public void d(Object obj) {
            tq tqVar = tq.this;
            int i2 = tqVar.f10765q;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                tqVar.f10765q = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    tqVar.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (tqVar.f10767s) {
                    tqVar.a3(false);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = tq.D;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13) {
                    if (tq.D == 13) {
                        y0.h.u0(tq.F);
                        z.k.s(227, 165, 2, 1, 0);
                    }
                    tq tqVar = tq.this;
                    if (tqVar.f10767s) {
                        tqVar.a3(false);
                    }
                }
                tq.D = u0.b.D;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.f17361w;
            if (i2 == 0) {
                st.z0(99, 0);
            } else {
                if (i2 != 1) {
                    return;
                }
                st.z0(99, 1);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 13 || o1.u.S(a.b.Q)) {
                int i2 = h0.c.E;
                if (i2 == 3 || i2 == 4 || i2 == 5) {
                    tq.this.a3(true);
                } else {
                    tq.this.a3(false);
                }
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            tq tqVar = tq.this;
            tqVar.f10763o = y0.f.Q0;
            if (u0.b.D == 13) {
                tqVar.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
            } else if (tqVar.f10767s) {
                tqVar.a3(false);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = SystemProperties.get("ro.fyt.platform", ProxyProperties.LOCAL_EXCL_LIST);
            if ("6521".equals(str)) {
                ToolsJni.cmd_31_fan_en(0);
            } else if ("6316".equals(str) || "6312".equals(str)) {
                ToolsJni.cmd_251_Normal_Io_Set(13, 0);
            } else if ("6315".equals(str) || "6318".equals(str) || "6319".equals(str)) {
                ToolsJni.cmd_251_Normal_Io_Set(14, 0);
            } else {
                ToolsJni.cmd_251_Normal_Io_Set(5, 0);
            }
            l0.b0.b(tq.this.C);
            tq tqVar = tq.this;
            tqVar.A = 5;
            tqVar.f10759k = false;
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            tq tqVar = tq.this;
            int i2 = tqVar.A - 1;
            tqVar.A = i2;
            if (i2 <= 0) {
                l0.b0.p0(tqVar.C);
                tq.this.A = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                tq tqVar2 = tq.this;
                tqVar2.m3(tqVar2.f10774z.b(10, 20));
                tq tqVar3 = tq.this;
                tqVar3.j3(tqVar3.f10774z.b(11, 36));
                tq tqVar4 = tq.this;
                tqVar4.n3(tqVar4.f10774z.b(15, 1));
                tq tqVar5 = tq.this;
                tqVar5.l3(tqVar5.f10774z.b(13, 0));
                tq tqVar6 = tq.this;
                tqVar6.k3(tqVar6.f10774z.b(23, 1));
                if (o1.u.S(a.b.Q) || u0.b.D == 13) {
                    return;
                }
                y0.h.u0(tq.F);
                y0.h.k(1);
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f10774z.a();
        u0.c.f17381m.a(this.B, 1);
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
        y0.g.f18105t.a(this.f10764p, 1);
        y0.g.f18096k.a(new a());
        h0.d.f2523a.a(this.f10762n, 1);
        u0.c.f17394z.a(this.f10761m, 1);
        u0.c.f17369a.a(this.f10760l, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 10) {
            st.j(bArr[i2 + 3] & 255, bArr[i2 + 4] & 255, bArr[i2 + 2] & 1, 480);
        }
        if (b2 == 53) {
            int i4 = i2 + 2;
            st.z0(98, (bArr[i4] >> 2) & 1);
            st.z0(100, (bArr[i4] >> 4) & 1);
            st.z0(101, (bArr[i4] >> 5) & 1);
            int i5 = (bArr[i4] >> 5) & 1;
            int i6 = (bArr[i4] >> 4) & 1;
            if (st.l0() && !l0.c0.f13066p) {
                boolean z2 = i5 == 0 && i6 == 1;
                boolean z3 = i5 == 1 && i6 == 0;
                int i7 = (i5 == 1 && i6 == 1) ? 1 : 0;
                l0.c0.f13070t = 0;
                l0.c0.f13068r = 0;
                l0.c0.f13072v = 0;
                if (z2) {
                    l0.c0.f13070t = 20;
                }
                if (z3) {
                    l0.c0.f13068r = 20;
                }
                if (i7 != 0) {
                    l0.c0.f13072v = 20;
                }
                u0.i.l3().h4(4096, z2);
                u0.i.l3().h4(8192, z3);
                u0.d.I3(139, i7);
            }
            int i8 = bArr[i2 + 8] & 255;
            if (i8 != 0) {
                u0.d.A3((i8 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
            } else {
                u0.d.A3(0);
            }
            st.z0(105, bArr[i2 + 3] & 255);
            st.z0(107, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(109, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(110, (bArr[i2 + 12] & 255) | ((bArr[i2 + 9] << 24) & (-16777216)) | ((bArr[i2 + 10] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 11] << 8) & 65280));
            return;
        }
        if (b2 == 57) {
            st.z0(118, (bArr[i2 + 2] & 255) + 1);
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b2) {
            case 1:
                int i9 = i2 + 2;
                if (this.f10750b != ((bArr[i9] >> 2) & 1)) {
                    int i10 = (bArr[i9] >> 2) & 1;
                    this.f10750b = i10;
                    if (u0.b.f17352r0 == 0) {
                        if (i10 == 1) {
                            if (!o1.u.a0()) {
                                this.f10752d = true;
                                SystemProperties.set("persist.lesc.video.ignore", "true");
                                a.i.a0(200L);
                                o1.u.z();
                                float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                                this.f10751c = y0.f.f18032c;
                                y0.h.t0((int) f2);
                            }
                            u0.d.C2(0);
                        } else if (i10 == 0) {
                            if (this.f10752d && o1.u.a0()) {
                                o1.u.k();
                                y0.h.t0(this.f10751c);
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                            }
                            this.f10752d = false;
                        }
                    }
                }
                break;
            case 2:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f10754f = b3 & 255;
                int i11 = 0;
                while (true) {
                    iArr = this.f10755g;
                    if (i11 < iArr.length) {
                        int i12 = this.f10754f;
                        if (i12 != iArr[i11][0]) {
                            i11++;
                        } else if (i12 != 0) {
                            this.f10753e = i11;
                        }
                    }
                }
                int i13 = this.f10754f;
                if (i13 == 1) {
                    if (H == 1 && (b4 & 255) == 1) {
                        l0.b0.l0(7, 0);
                        l0.b0.l0(7, 1);
                        break;
                    }
                } else if (i13 == 2) {
                    if (H == 1 && (b4 & 255) == 1) {
                        l0.b0.l0(8, 0);
                        l0.b0.l0(8, 1);
                        break;
                    }
                } else if (i13 != 6) {
                    if (i13 != 21) {
                        switch (i13) {
                            case 37:
                            case 38:
                            case 39:
                                break;
                            default:
                                int i14 = b4 & 255;
                                if (i14 != 1) {
                                    if (i14 == 0) {
                                        int i15 = this.f10753e;
                                        if (i15 < iArr.length && i15 != 255) {
                                            l0.b0.l0(iArr[i15][1], 1);
                                        }
                                        this.f10753e = 255;
                                    }
                                } else if (i11 < iArr.length) {
                                    l0.b0.l0(iArr[i11][1], 0);
                                }
                                break;
                        }
                    }
                    if ((b4 & 255) == 1 && !o1.u.a0()) {
                        o1.u.z();
                        break;
                    }
                } else if (H == 1 && (b4 & 255) == 1) {
                    l0.b0.l0(12, 0);
                    l0.b0.l0(12, 1);
                    break;
                }
                break;
            case 3:
                int i16 = i2 + 2;
                st.z0(10, (bArr[i16] >> 7) & 1);
                st.z0(11, (bArr[i16] >> 6) & 1);
                st.z0(12, (bArr[i16] >> 5) & 1);
                st.z0(13, (bArr[i16] >> 4) & 1);
                st.z0(65, (bArr[i16] >> 1) & 1);
                st.z0(16, (bArr[i16] >> 0) & 1);
                st.z0(14, (bArr[i16] >> 2) & 1);
                int i17 = i2 + 3;
                st.z0(18, (bArr[i17] >> 7) & 1);
                st.z0(19, (bArr[i17] >> 6) & 1);
                st.z0(20, (bArr[i17] >> 5) & 1);
                st.z0(21, (bArr[i17] >> 0) & 15);
                int i18 = i2 + 4;
                int i19 = bArr[i18] & 255;
                int i20 = i2 + 5;
                int i21 = bArr[i20] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i19 = bArr[i20] & 255;
                    i21 = bArr[i18] & 255;
                }
                if (i19 == 0) {
                    st.z0(27, -2);
                } else if (i19 != 255) {
                    st.z0(27, i19);
                } else {
                    st.z0(27, -3);
                }
                if (i21 == 0) {
                    st.z0(28, -2);
                } else if (i21 != 255) {
                    st.z0(28, i21);
                } else {
                    st.z0(28, -3);
                }
                if (((bArr[i2 + 8] >> 2) & 1) == 1) {
                    l0.b0.l0(62, 0);
                    l0.b0.l0(62, 1);
                }
                break;
            case 4:
                u0.d.R2(l0.c0.E1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E1(bArr[i2 + 5] & 255));
                break;
            case 5:
                int i22 = i2 + 2;
                int i23 = bArr[i22] & 255;
                int i24 = i2 + 3;
                int i25 = bArr[i24] & 255;
                int i26 = i2 + 4;
                int i27 = bArr[i26] & 255;
                int i28 = i2 + 5;
                int i29 = bArr[i28] & 255;
                if (i23 == 0 && i25 == 0 && i27 == 0 && i29 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i23 || l0.c0.f13058h != i25 || l0.c0.f13059i != i27 || l0.c0.f13060j != i29) && !o1.u.a0() && this.f10750b == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 8;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i23;
                l0.c0.f13058h = i25;
                l0.c0.f13059i = i27;
                l0.c0.f13060j = i29;
                u0.d.D2(l0.c0.E1(bArr[i22] & 255));
                u0.d.E2(l0.c0.E1(bArr[i24] & 255));
                u0.d.F2(l0.c0.E1(bArr[i26] & 255));
                u0.d.G2(l0.c0.E1(bArr[i28] & 255));
                break;
            case 6:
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
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f10774z.j();
        u0.c.f17381m.d(this.B);
        l0.b0.p0(this.C);
        y0.g.f18105t.d(this.f10764p);
        u0.c.f17369a.d(this.f10760l);
        h0.d.f2523a.d(this.f10762n);
        u0.c.f17394z.d(this.f10761m);
        y0.g.f18096k.d(new b());
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 120) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if ((iArr[0] & 255) == 253) {
                m3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 244) {
                k3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 252) {
                j3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 247) {
                n3(iArr[1]);
                return;
            } else if ((iArr[0] & 255) == 250) {
                l3(iArr[1]);
                return;
            } else {
                z.k.s(227, 168, 2, iArr[0], iArr[1]);
                return;
            }
        }
        if (i2 == 1) {
            z.k.s(227, 167, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 130, 3, iArr[0], iArr[1], iArr[2]);
            return;
        }
        if (i2 == 3) {
            z.k.s(227, 169, 1, iArr[0]);
            return;
        }
        if (i2 != 6) {
            return;
        }
        if (iArr[0] == 0 && !SystemProperties.getBoolean("persist.lesc.video.ignore", false)) {
            y0.h.u0(E);
        }
        if (pt.U == 1) {
            o1.x.x(pt.f9201f, 1001, iArr[0]);
        }
    }

    public final void a3(boolean z2) {
        if (u0.b.f17301a0 == 0) {
            return;
        }
        n1.b bVarP = a.f.p();
        LogType logType = LogType.CANBUS;
        bVarP.t(logType, "SoundChangeTo 1111111=== " + this.f10767s);
        if (this.f10767s == z2) {
            return;
        }
        this.f10767s = z2;
        a.f.p().t(logType, "SoundChangeTo 222222=== " + this.f10767s);
        String str = SystemProperties.get("ro.fyt.platform", ProxyProperties.LOCAL_EXCL_LIST);
        if ("6521".equals(str)) {
            if (z2) {
                ToolsJni.cmd_31_fan_en(1);
                return;
            } else {
                ToolsJni.cmd_31_fan_en(0);
                return;
            }
        }
        if ("6316".equals(str) || "6312".equals(str)) {
            if (z2) {
                ToolsJni.cmd_251_Normal_Io_Set(13, 1);
                return;
            } else {
                ToolsJni.cmd_251_Normal_Io_Set(13, 0);
                return;
            }
        }
        if ("6315".equals(str) || "6318".equals(str) || "6319".equals(str)) {
            if (z2) {
                ToolsJni.cmd_251_Normal_Io_Set(14, 1);
                return;
            } else {
                ToolsJni.cmd_251_Normal_Io_Set(14, 0);
                return;
            }
        }
        if (z2) {
            ToolsJni.cmd_251_Normal_Io_Set(5, 1);
        } else {
            ToolsJni.cmd_251_Normal_Io_Set(5, 0);
        }
    }

    public final void j3(int i2) {
        st.z0(114, i2);
        F = i2;
        int iB = this.f10774z.b(11, 36);
        int i3 = F;
        if (iB != i3) {
            this.f10774z.g(11, i3);
        }
    }

    public final void k3(int i2) {
        st.z0(119, i2);
        I = i2;
        if (this.f10774z.b(23, 1) != I) {
            SystemProperties.set("persist.sys.allscreenon", String.format(Locale.US, "%d", Integer.valueOf(I)));
            this.f10774z.g(23, I);
        }
    }

    public final void l3(int i2) {
        st.z0(117, i2);
        G = i2;
        if (pt.f9191a == 3867080) {
            z.k.s(227, 170, 1, G);
        }
        int iB = this.f10774z.b(13, 0);
        int i3 = G;
        if (iB != i3) {
            this.f10774z.g(13, i3);
        }
    }

    public final void m3(int i2) {
        st.z0(113, i2);
        E = i2;
        int iB = this.f10774z.b(10, 20);
        int i3 = E;
        if (iB != i3) {
            this.f10774z.g(10, i3);
        }
    }

    public final void n3(int i2) {
        st.z0(115, i2);
        H = i2;
        int iB = this.f10774z.b(15, 1);
        int i3 = H;
        if (iB != i3) {
            this.f10774z.g(15, i3);
        }
    }
}
