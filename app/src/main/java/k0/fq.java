package k0;

import android.content.Intent;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import com.syu.jni.ToolsJni;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class fq extends nt {
    public static int F = 255;
    public static int G = 20;
    public static int H = 36;
    public static int I;
    public static int J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5426c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f5427d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{19, 34}, new int[]{20, 35}, new int[]{135, 0}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5428e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5429f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5430g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5431h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f5432i = new f();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5433j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f5434k = new g();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5435l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5436m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5437n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5438o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5439p = 10;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f5440q = 11;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f5441r = 15;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f5442s = 14;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public o1.g0 f5443t = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f5444u = new h();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f5445v = new i();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Runnable f5446w = new j();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5447x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f5448y = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Runnable f5449z = new k();
    public Runnable A = new l();
    public Runnable B = new a();
    public int C = 0;
    public Runnable D = new b();
    public Runnable E = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            byte b2 = (byte) (!DateFormat.is24HourFormat(App.c()) ? 1 : 0);
            int i2 = time.hour;
            int i3 = time.minute;
            int i4 = pt.f9191a;
            if (i4 == 2949575 || i4 == 12648904) {
                return;
            }
            z.k.s(227, 157, 3, i2, i3, (b2 << 7) & 128);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(fq.this.E);
            fq.this.C = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fq fqVar = fq.this;
            int i2 = fqVar.C - 1;
            fqVar.C = i2;
            if (i2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(fqVar.E);
                fq.this.C = 5;
            }
        }
    }

    public class d implements o1.p {
        public d() {
        }

        @Override // o1.p
        public void d(Object obj) {
            fq fqVar = fq.this;
            int i2 = fqVar.f5437n;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                fqVar.f5437n = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    fqVar.c3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (fqVar.f5435l) {
                    fqVar.c3(false);
                }
            }
        }
    }

    public class e implements o1.p {
        public e() {
        }

        @Override // o1.p
        public void d(Object obj) {
            fq fqVar = fq.this;
            int i2 = fqVar.f5437n;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                fqVar.f5437n = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    fqVar.c3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (fqVar.f5435l) {
                    fqVar.c3(false);
                }
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = fq.F;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13) {
                    fq fqVar = fq.this;
                    if (fqVar.f5435l) {
                        fqVar.c3(false);
                    }
                }
                fq.F = u0.b.D;
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fq.this.f5433j = y0.f.Q0;
            a.f.p().t(LogType.CANBUS, "mCarSendNaviSound DataSound.sNaviSoundOn= " + y0.f.Q0);
            if (u0.b.D == 13) {
                fq.this.c3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                return;
            }
            fq fqVar = fq.this;
            if (fqVar.f5435l) {
                fqVar.c3(false);
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = h0.c.P / 1000;
            z.k.s(-29, -100, 3, (i2 / BatchedScanSettings.MAX_INTERVAL_SEC) & 255, ((i2 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60) & 255, (i2 % 60) & 255);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 3) {
                fq.this.a3((byte) 5, (byte) 2, u0.b.l3);
                fq.this.a3((byte) 5, (byte) 3, u0.b.m3);
                fq.this.a3((byte) 5, (byte) 4, u0.b.n3);
            } else {
                fq.this.a3((byte) 4, (byte) 2, u0.b.l3);
                fq.this.a3((byte) 4, (byte) 3, u0.b.m3);
                fq.this.a3((byte) 4, (byte) 4, u0.b.n3);
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = h0.c.E;
            int i3 = 5;
            boolean z2 = false;
            boolean z3 = true;
            if (i2 != 0 && i2 != 1) {
                if (i2 == 2) {
                    i3 = 6;
                } else if (i2 == 3) {
                    i3 = 2;
                } else if (i2 != 4) {
                    i3 = i2 != 5 ? 0 : 3;
                } else {
                    i3 = 1;
                }
            }
            if (fq.this.f5447x != i3) {
                if ((fq.this.f5447x == 1 || fq.this.f5447x == 2 || fq.this.f5447x == 3) && i3 == 6) {
                    fq fqVar = fq.this;
                    fqVar.q3(4, fqVar.f5448y);
                    a.i.a0(100L);
                }
                fq.this.f5447x = i3;
                z2 = true;
            }
            if (fq.this.f5448y.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                fq.this.f5448y = h0.c.f2498h;
                if (fq.this.f5448y == null) {
                    fq.this.f5448y = ProxyProperties.LOCAL_EXCL_LIST;
                    z3 = z2;
                }
            }
            if (z3) {
                fq fqVar2 = fq.this;
                fqVar2.q3(fqVar2.f5447x, fq.this.f5448y);
            }
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fq.this.b3();
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.f9195c != 242) {
                return;
            }
            z.k.s(227, -30, 1, 1);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f5443t.a();
        u0.c.f17381m.a(this.D, 1);
        st.A(this.A);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8835l = 0;
        if (pt.f9191a == 2949575) {
            otVar.f8835l = 1;
            u0.c.f17369a.a(this.f5432i, 1);
            y0.g.f18105t.a(this.f5434k, 1);
            y0.g.f18096k.a(new d());
        }
        st.A(this.B);
        u0.c.f17383o.a(this.f5445v, 1);
        u0.c.f17384p.a(this.f5445v, 1);
        u0.c.f17385q.a(this.f5445v, 1);
        u0.c.f17387s.a(this.f5445v, 1);
        w0.e.f17810a.a(this.f5449z, 1);
        w0.e.f17814e.a(this.f5449z, 1);
        h0.d.f2523a.a(this.f5446w, 1);
        h0.d.f2525c.a(this.f5446w, 1);
        h0.d.f2526d.a(this.f5444u, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 29) {
            int i4 = i2 + 2;
            int i5 = bArr[i4] & 255;
            int i6 = i2 + 3;
            int i7 = bArr[i6] & 255;
            int i8 = i2 + 4;
            int i9 = bArr[i8] & 255;
            int i10 = i2 + 5;
            int i11 = bArr[i10] & 255;
            if (i5 == 0 && i7 == 0 && i9 == 0 && i11 == 0) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i5 || l0.c0.f13058h != i7 || l0.c0.f13059i != i9 || l0.c0.f13060j != i11) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 4;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i5;
            l0.c0.f13058h = i7;
            l0.c0.f13059i = i9;
            l0.c0.f13060j = i11;
            u0.d.D2(l0.c0.V0(bArr[i4] & 255));
            u0.d.E2(l0.c0.V0(bArr[i6] & 255));
            u0.d.F2(l0.c0.V0(bArr[i8] & 255));
            u0.d.G2(l0.c0.V0(bArr[i10] & 255));
        }
        if (b2 == 30) {
            u0.d.R2(l0.c0.V0(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.V0(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.V0(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.V0(bArr[i2 + 5] & 255));
            return;
        }
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f5426c = b3 & 255;
            int i12 = 0;
            while (true) {
                iArr = this.f5427d;
                if (i12 >= iArr.length) {
                    break;
                }
                int i13 = this.f5426c;
                if (i13 == iArr[i12][0]) {
                    if (i13 == 0) {
                        break;
                    }
                    this.f5425b = i12;
                    break;
                }
                i12++;
            }
            int i14 = b4 & 255;
            if (i14 == 1) {
                if (i12 < iArr.length) {
                    l0.b0.l0(iArr[i12][1], 0);
                    return;
                }
                return;
            } else {
                if (i14 == 0) {
                    int i15 = this.f5425b;
                    if (i15 < iArr.length && i15 != 255) {
                        l0.b0.l0(iArr[i15][1], 1);
                    }
                    this.f5425b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 36) {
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
            return;
        }
        if (b2 == 38) {
            int i16 = i2 + 2;
            st.z0(98, (bArr[i16] >> 4) & 15);
            st.z0(99, (bArr[i16] >> 0) & 15);
            int i17 = i2 + 3;
            st.z0(100, (bArr[i17] >> 7) & 1);
            st.z0(101, (bArr[i17] >> 0) & 15);
            int i18 = i2 + 4;
            st.z0(102, (bArr[i18] >> 7) & 1);
            st.z0(103, (bArr[i18] >> 6) & 1);
            st.z0(104, (bArr[i18] >> 5) & 1);
            int i19 = i2 + 5;
            st.z0(106, (bArr[i19] >> 7) & 1);
            st.z0(107, (bArr[i19] >> 6) & 1);
            st.z0(108, (bArr[i19] >> 5) & 1);
            st.z0(109, (bArr[i19] >> 4) & 1);
            st.z0(110, (bArr[i19] >> 3) & 1);
            st.z0(111, (bArr[i19] >> 2) & 1);
            int i20 = i2 + 6;
            st.z0(112, (bArr[i20] >> 7) & 1);
            st.z0(113, (bArr[i20] >> 6) & 1);
            st.z0(114, (bArr[i20] >> 4) & 3);
            st.z0(121, (bArr[i20] >> 3) & 1);
            st.z0(122, (bArr[i20] >> 0) & 7);
            st.z0(115, bArr[i2 + 7] & 255);
            st.z0(116, bArr[i2 + 8] & 255);
            st.z0(105, (bArr[i2 + 9] >> 0) & 255);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 125) {
            int i21 = bArr[i2 + 2] & 255;
            if (i21 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i22 = i2 + 3;
                    l0.c0.b((bArr[i22] >> 3) & 1, (bArr[i22] >> 4) & 1, 0);
                } else {
                    int i23 = i2 + 3;
                    l0.c0.a((bArr[i23] >> 3) & 1, (bArr[i23] >> 4) & 1, 0);
                }
                o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i2 + 3] & 255}, null, null);
                return;
            }
            if (i21 == 3) {
                int i24 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i24);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i24}, null, null);
                return;
            } else {
                if (i21 != 8) {
                    return;
                }
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f5428e = true;
                return;
            }
        }
        if (b2 == 40) {
            int i25 = i2 + 2;
            st.z0(10, (bArr[i25] >> 7) & 1);
            st.z0(11, (bArr[i25] >> 6) & 1);
            st.z0(12, (bArr[i25] >> 5) & 1);
            st.z0(49, (bArr[i25] >> 4) & 1);
            st.z0(13, (bArr[i25] >> 3) & 1);
            st.z0(14, (bArr[i25] >> 2) & 1);
            st.z0(15, (bArr[i25] >> 1) & 1);
            int i26 = i2 + 3;
            st.z0(18, (bArr[i26] >> 7) & 1);
            st.z0(19, (bArr[i26] >> 6) & 1);
            st.z0(20, (bArr[i26] >> 5) & 1);
            st.z0(21, bArr[i26] & DhcpPacket.DHCP_DOMAIN_NAME);
            int i27 = i2 + 6;
            st.z0(37, (bArr[i27] >> 0) & 1);
            int i28 = i2 + 4;
            int i29 = bArr[i28] & 255;
            int i30 = i2 + 5;
            int i31 = bArr[i30] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i29 = bArr[i30] & 255;
                i31 = bArr[i28] & 255;
            }
            if (i29 == 0) {
                st.z0(27, -2);
            } else if (i29 == 255) {
                st.z0(27, -3);
            } else if (pt.f9203g[37] == 1) {
                st.z0(27, i29 * 10);
            } else {
                st.z0(27, i29 * 5);
            }
            if (i31 == 0) {
                st.z0(28, -2);
            } else if (i31 == 255) {
                st.z0(28, -3);
            } else if (pt.f9203g[37] == 1) {
                st.z0(28, i31 * 10);
            } else {
                st.z0(28, i31 * 5);
            }
            st.z0(65, (bArr[i27] >> 7) & 1);
            st.z0(16, (bArr[i27] >> 6) & 1);
            return;
        }
        if (b2 == 41) {
            if (this.f5428e) {
                return;
            }
            int i32 = i2 + 3;
            if ((bArr[i32] & 8) != 0) {
                st.i(bArr[i2 + 2] & 255, (bArr[i32] & DhcpPacket.DHCP_DOMAIN_NAME) | 240, false, 380);
                return;
            } else {
                st.i(bArr[i2 + 2] & 255, bArr[i32] & DhcpPacket.DHCP_DOMAIN_NAME, false, 380);
                return;
            }
        }
        if (b2 == 64) {
            st.z0(117, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(118, bArr[i2 + 4] & 255);
            int i33 = pt.f9191a;
            if (i33 != 2949575 && i33 != 12648904) {
                int i34 = i2 + 5;
                if (this.f5430g != ((bArr[i34] >> 0) & 1)) {
                    this.f5430g = (bArr[i34] >> 0) & 1;
                    if (!st.j0().equals("com.syu.carinfo.rzc.sanlin.RZCVinFastPlusCarInfo")) {
                        Intent intent = new Intent();
                        intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.sanlin.RZCVinFastPlusCarInfo");
                        intent.addCategory(Intent.CATEGORY_DEFAULT);
                        intent.setFlags(268435456);
                        App.c().startActivity(intent);
                    }
                }
            }
            st.z0(119, (bArr[i2 + 5] >> 0) & 1);
            st.z0(120, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] << 8) & 65280));
            return;
        }
        if (b2 == 65) {
            int i35 = bArr[i2 + 2] & 255;
            if (this.f5429f != i35) {
                if (i35 == 1) {
                    if (!st.j0().equals("com.syu.carinfo.xp.xiandai.XiandaiSosPage")) {
                        l3();
                    }
                } else if (i35 == 0 && st.j0().equals("com.syu.carinfo.xp.xiandai.XiandaiSosPage")) {
                    l0.b0.l0(6, 0);
                    l0.b0.l0(6, 1);
                }
                this.f5429f = i35;
                return;
            }
            return;
        }
        switch (b2) {
            case 80:
                int i36 = pt.f9191a;
                if (i36 == 2949575 || i36 == 12648904) {
                    int i37 = i2 + 2;
                    if (bArr[i37] == 2) {
                        if (o1.u.a0()) {
                            l0.b0.l0(6, 0);
                            l0.b0.l0(6, 1);
                        }
                        break;
                    } else if (bArr[i37] == 1 && !o1.u.a0()) {
                        o1.u.z();
                        break;
                    }
                }
                break;
            case 81:
                int i38 = pt.f9191a;
                if (i38 == 2949575 || i38 == 12648904) {
                    st.z0(127, bArr[i2 + 2] & 255);
                }
                break;
            case 82:
                int i39 = i2 + 2;
                st.z0(1031, bArr[i39] & 255);
                o1.x[] xVarArr = pt.f9201f;
                o1.x.C(xVarArr, 1049, new int[]{1, bArr[i39] & 255}, null, null);
                o1.x.C(xVarArr, 1049, new int[]{5, bArr[i2 + 3] & 255}, null, null);
                o1.x.C(xVarArr, 1049, new int[]{24, bArr[i2 + 4] & 255}, null, null);
                o1.x.C(xVarArr, 1049, new int[]{3, bArr[i2 + 5] & 255}, null, null);
                int i40 = bArr[i2 + 6] & 255;
                if (i40 == 1) {
                    o1.x.C(xVarArr, 1049, new int[]{4, 1}, null, null);
                } else if (i40 == 2 || i40 != 3) {
                    o1.x.C(xVarArr, 1049, new int[]{4, 2}, null, null);
                } else {
                    o1.x.C(xVarArr, 1049, new int[]{4, 3}, null, null);
                }
                o1.x.C(xVarArr, 1049, new int[]{28, bArr[i2 + 7] & 255}, null, null);
                int i41 = bArr[i2 + 8] & 255;
                if (i41 == 1) {
                    o1.x.C(xVarArr, 1049, new int[]{26, 1}, null, null);
                } else if (i41 != 2) {
                    o1.x.C(xVarArr, 1049, new int[]{26, 0}, null, null);
                } else {
                    o1.x.C(xVarArr, 1049, new int[]{26, 3}, null, null);
                }
                int i42 = i2 + 9;
                if (bArr[i42] == 0) {
                    o1.x.C(xVarArr, 1049, new int[]{10, 1}, null, null);
                } else if (bArr[i42] == 1) {
                    o1.x.C(xVarArr, 1049, new int[]{10, 0}, null, null);
                }
                break;
            case 83:
                int i43 = i2 + 2;
                if (bArr[i43] == 0) {
                    o1.x.C(pt.f9201f, 1049, new int[]{25, 2}, null, null);
                } else if (bArr[i43] == 1) {
                    o1.x.C(pt.f9201f, 1049, new int[]{25, 1}, null, null);
                }
                break;
            case 84:
                int i44 = i2 + 2;
                if (bArr[i44] == 0) {
                    o1.x.C(pt.f9201f, 1049, new int[]{9, 0}, null, null);
                } else if (bArr[i44] == 1) {
                    o1.x.C(pt.f9201f, 1049, new int[]{9, 1}, null, null);
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f5443t.j();
        st.r0(this.A);
        u0.c.f17381m.d(this.D);
        l0.b0.p0(this.E);
        st.r0(this.B);
        u0.c.f17383o.a(this.f5445v, 1);
        u0.c.f17384p.a(this.f5445v, 1);
        u0.c.f17385q.a(this.f5445v, 1);
        u0.c.f17387s.a(this.f5445v, 1);
        w0.e.f17810a.a(this.f5449z, 1);
        w0.e.f17814e.a(this.f5449z, 1);
        h0.d.f2523a.a(this.f5446w, 1);
        h0.d.f2525c.a(this.f5446w, 1);
        h0.d.f2526d.d(this.f5444u);
        y0.g.f18105t.d(this.f5434k);
        u0.c.f17369a.d(this.f5432i);
        y0.g.f18096k.d(new e());
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 128) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 131, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 199, 6, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5]);
            return;
        }
        if (i2 == 3) {
            if ((iArr[0] & 255) == 253) {
                o3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 252) {
                m3(iArr[1]);
                return;
            } else if ((iArr[0] & 255) == 249) {
                n3(iArr[1]);
                return;
            } else {
                if ((iArr[0] & 255) == 247) {
                    p3(iArr[1]);
                    return;
                }
                return;
            }
        }
        if (i2 == 5) {
            z.k.s(227, 228, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
            return;
        }
        if (i2 == 43) {
            z.k.s(227, 229, 1, iArr[0]);
            return;
        }
        if (i2 == 46) {
            z.k.s(227, 227, 1, iArr[0]);
            return;
        }
        if (i2 == 238) {
            z.k.s(227, 134, 1, iArr[0]);
            return;
        }
        if (i2 != 1040) {
            return;
        }
        a.f.p().t(LogType.CANBUS, "FinalCanbus.C_CMD_6606 --- " + o1.b0.e(iArr, 0, iArr.length));
        if (iArr[0] != 25) {
            return;
        }
        z.k.s(227, 230, 2, iArr[1], iArr[2]);
    }

    public final void a3(byte b2, byte b3, String str) {
        if (str == null) {
            str = "Unkown";
        }
        int[] iArr = new int[37];
        for (int i2 = 0; i2 < 37; i2++) {
            iArr[i2] = 0;
        }
        byte[] bytes = str.getBytes();
        iArr[0] = 227;
        iArr[1] = 153;
        iArr[2] = 34;
        iArr[3] = b2;
        iArr[4] = b3;
        int length = bytes.length <= 32 ? bytes.length : 32;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3 + 5] = bytes[i3];
        }
        z.k.s(iArr);
    }

    public final void b3() {
        int i2 = w0.d.f17791h;
        if (i2 - 65536 == 0 || 1 == i2 - 65536 || 2 == i2 - 65536) {
            int[] iArr = new int[37];
            for (int i3 = 0; i3 < 37; i3++) {
                iArr[i3] = 0;
            }
            iArr[0] = 227;
            iArr[1] = 153;
            iArr[2] = 34;
            iArr[3] = 1;
            iArr[4] = 1;
            int i4 = w0.d.f17792i;
            iArr[5] = (i4 >> 8) & 255;
            iArr[6] = i4 & 255;
            z.k.s(iArr);
        }
    }

    public final void c3(boolean z2) {
        if (u0.b.f17301a0 == 0) {
            return;
        }
        n1.b bVarP = a.f.p();
        LogType logType = LogType.CANBUS;
        bVarP.t(logType, "SoundChangeTo 1111111=== " + this.f5435l);
        if (this.f5435l == z2) {
            return;
        }
        this.f5435l = z2;
        a.f.p().t(logType, "SoundChangeTo 222222=== " + this.f5435l);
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

    public final void l3() {
        try {
            if (st.j0().equals("com.syu.carinfo.xp.xiandai.XiandaiSosPage")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.xp.xiandai.XiandaiSosPage");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void m3(int i2) {
        st.z0(124, i2);
        H = i2;
        int iB = this.f5443t.b(11, 36);
        int i3 = H;
        if (iB != i3) {
            this.f5443t.g(11, i3);
        }
    }

    public final void n3(int i2) {
        st.z0(126, i2);
        J = i2;
        int iB = this.f5443t.b(14, 0);
        int i3 = J;
        if (iB != i3) {
            this.f5443t.g(14, i3);
        }
    }

    public final void o3(int i2) {
        st.z0(123, i2);
        G = i2;
        int iB = this.f5443t.b(10, 20);
        int i3 = G;
        if (iB != i3) {
            this.f5443t.g(10, i3);
        }
    }

    public final void p3(int i2) {
        st.z0(125, i2);
        I = i2;
        int iB = this.f5443t.b(15, 0);
        int i3 = I;
        if (iB != i3) {
            this.f5443t.g(15, i3);
        }
    }

    public final void q3(int i2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr = new int[28];
        for (int i3 = 0; i3 < 28; i3++) {
            iArr[i3] = 0;
        }
        byte[] bytes = str.getBytes();
        iArr[0] = 227;
        iArr[1] = 155;
        iArr[2] = 25;
        iArr[3] = i2;
        int length = str.length() <= 24 ? str.length() : 24;
        for (int i4 = 0; i4 < length; i4++) {
            iArr[i4 + 4] = bytes[i4];
        }
        z.k.s(iArr);
    }
}
