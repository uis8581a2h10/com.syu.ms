package k0;

import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.BatteryStats;
import android.os.Process;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import com.syu.jni.ToolsJni;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class yg extends nt {
    public static int L = 0;
    public static int M = 0;
    public static int N = 0;
    public static int O = 0;
    public static int P = 255;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12518c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12519d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{6, 12}, new int[]{7, 76}, new int[]{8, 18}, new int[]{9, 26}, new int[]{10, 34}, new int[]{11, 35}, new int[]{12, 9}, new int[]{13, 82}, new int[]{14, 33}, new int[]{15, 32}, new int[]{16, 6}, new int[]{17, -1}, new int[]{18, -1}, new int[]{19, -1}, new int[]{20, -1}, new int[]{21, 24}, new int[]{22, 1}, new int[]{23, 54}, new int[]{24, 0}, new int[]{25, 13}, new int[]{26, 58}, new int[]{27, 5}, new int[]{29, 38}, new int[]{32, 36}, new int[]{33, 74}, new int[]{34, 75}, new int[]{35, 25}, new int[]{36, 54}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12520e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12521f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12522g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12523h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f12524i = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f12525j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12526k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f12527l = new e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12528m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12529n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12530o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f12531p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12532q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f12533r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f12534s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f12535t = new h();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f12536u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f12537v = 13;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f12538w = 7;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f12539x = 2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public o1.g0 f12540y = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f12541z = 0;
    public Runnable A = new i();
    public Runnable B = new j();
    public int C = 0;
    public Runnable D = new k();
    public long E = -1;
    public byte F = -1;
    public float G = 0.0f;
    public int H = 255;
    public int I = 255;
    public Runnable J = new a();
    public Runnable K = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yg.this.G = u0.b.f17354s0;
            o1.b0.i("GPS: " + u0.b.f17354s0);
            if (yg.this.G > 360.0f) {
                yg.f3(yg.this, 360.0f);
            }
            if (yg.this.G < 0.0f) {
                yg.f3(yg.this, 360.0f);
                yg ygVar = yg.this;
                ygVar.G = 360.0f - Math.abs(ygVar.G);
            }
            if ((yg.this.G <= 22.5d && yg.this.G >= 0.0f) || (yg.this.G >= 337.5d && yg.this.G <= 360.0f)) {
                yg.this.I = 1;
            } else if (yg.this.G > 22.5d && yg.this.G < 67.5d) {
                yg.this.I = 2;
            } else if (yg.this.G >= 67.5d && yg.this.G <= 112.5d) {
                yg.this.I = 3;
            } else if (yg.this.G > 112.5d && yg.this.G < 157.5d) {
                yg.this.I = 4;
            } else if (yg.this.G >= 157.5d && yg.this.G <= 202.5d) {
                yg.this.I = 5;
            } else if (yg.this.G > 202.5d && yg.this.G < 247.5d) {
                yg.this.I = 6;
            } else if (yg.this.G >= 247.5d && yg.this.G <= 292.5d) {
                yg.this.I = 7;
            } else if (yg.this.G <= 292.5d || yg.this.G >= 337.5d) {
                yg.this.I = 0;
            } else {
                yg.this.I = 8;
            }
            if (yg.this.I != yg.this.H) {
                z.k.s(227, -58, 2, 16, yg.this.I);
                yg ygVar2 = yg.this;
                ygVar2.H = ygVar2.I;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.H();
            a.f.p().t(LogType.CANBUS, "appId_prev === " + yg.P + "    DataMain.sAppId === " + u0.b.D);
            switch (pt.f9191a) {
                case 9830855:
                case 9896391:
                case 9961927:
                case 10289607:
                case 12583367:
                case 13500871:
                    int i2 = yg.P;
                    int i3 = u0.b.D;
                    if (i2 != i3) {
                        if (i3 != 13) {
                            z.k.s(227, -126, 3, 0, 0, 0);
                            SystemProperties.set("persist.lesc.video.ignore", "false");
                            st.z0(151, 0);
                            yg ygVar = yg.this;
                            if (ygVar.f12528m) {
                                ygVar.a3(false);
                            }
                        }
                        yg.P = u0.b.D;
                    }
                    break;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.D;
            if (i2 == 8 || i2 == 10 || i2 == 9) {
                yg.this.u3((byte) -56, u0.b.l3);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            int i2 = w0.d.f17791h;
            if (i2 < 65536 || i2 > 65538) {
                str = ((((((ProxyProperties.LOCAL_EXCL_LIST + ((w0.d.f17792i / 1000) % 10)) + ((w0.d.f17792i / 100) % 10)) + ((w0.d.f17792i / 10) % 10)) + (w0.d.f17792i % 10)) + 'K') + DateFormat.HOUR) + DateFormat.TIME_ZONE;
            } else if (w0.d.f17792i / 10000 == 0) {
                str = (((((((ProxyProperties.LOCAL_EXCL_LIST + ((w0.d.f17792i / 1000) % 10)) + ((w0.d.f17792i / 100) % 10)) + '.') + ((w0.d.f17792i / 10) % 10)) + (w0.d.f17792i % 10)) + DateFormat.MONTH) + DateFormat.HOUR) + DateFormat.TIME_ZONE;
            } else {
                str = ((((((((ProxyProperties.LOCAL_EXCL_LIST + (w0.d.f17792i / 10000)) + ((w0.d.f17792i / 1000) % 10)) + ((w0.d.f17792i / 100) % 10)) + '.') + ((w0.d.f17792i / 10) % 10)) + (w0.d.f17792i % 10)) + DateFormat.MONTH) + DateFormat.HOUR) + DateFormat.TIME_ZONE;
            }
            yg.this.u3((byte) -56, str);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.D;
            int i3 = yg.this.f12526k;
            if (i2 != i3) {
                if (i3 == 13) {
                    switch (pt.f9191a) {
                        case 1900998:
                        case 6291895:
                        case 6422967:
                        case 9830855:
                        case 9896391:
                        case 9961927:
                        case 10289607:
                        case 12517831:
                        case 12583367:
                        case 13500871:
                            if (yg.O == 1) {
                                z.k.s(227, 165, 2, 1, 0);
                            }
                            break;
                    }
                }
                yg.this.f12526k = u0.b.D;
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yg.this.f12530o = y0.f.Q0;
            if (u0.b.D == 13 || o1.u.a0()) {
                yg.this.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                return;
            }
            yg ygVar = yg.this;
            if (ygVar.f12528m) {
                ygVar.a3(false);
            }
        }
    }

    public class g implements o1.p {
        public g() {
        }

        @Override // o1.p
        public void d(Object obj) {
            yg ygVar = yg.this;
            int i2 = ygVar.f12532q;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                ygVar.f12532q = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13 || o1.u.a0()) {
                    yg.this.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                    return;
                }
                yg ygVar2 = yg.this;
                if (ygVar2.f12528m) {
                    ygVar2.a3(false);
                }
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1 || o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                z.k.s(227, 255, 1, 10);
            }
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (pt.f9191a) {
                case 9830855:
                case 9896391:
                case 9961927:
                case 10289607:
                case 12583367:
                case 13500871:
                    SystemProperties.set("persist.lesc.video.ignore", "false");
                    st.z0(151, 0);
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
                    break;
            }
            l0.b0.b(yg.this.B);
            yg.this.f12541z = 5;
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yg ygVar = yg.this;
            int i2 = ygVar.f12541z - 1;
            ygVar.f12541z = i2;
            if (i2 <= 0) {
                l0.b0.p0(ygVar.B);
                yg.this.f12541z = 5;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            yg ygVar2 = yg.this;
            ygVar2.x3(ygVar2.f12540y.b(1, 0));
            yg ygVar3 = yg.this;
            ygVar3.v3(ygVar3.f12540y.b(2, 0));
            if (u0.b.f17301a0 == 1) {
                switch (pt.f9191a) {
                    case 1900998:
                    case 6291895:
                    case 9896391:
                    case 9961927:
                    case 10289607:
                        z.k.s(227, 198, 2, 19, 1);
                        break;
                    case 2556358:
                    case 3408311:
                    case 6226359:
                    case 6422967:
                    case 9830855:
                        z.k.s(227, 198, 2, 19, 0);
                        break;
                    case 12517831:
                    case 12583367:
                    case 13500871:
                        z.k.s(227, 198, 2, 19, 2);
                        break;
                }
                switch (pt.f9191a) {
                    case 1900998:
                    case 6422967:
                    case 9830855:
                    case 9896391:
                    case 9961927:
                    case 10289607:
                    case 12517831:
                    case 12583367:
                    case 13500871:
                        if (st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18")) {
                            yg ygVar4 = yg.this;
                            ygVar4.w3(ygVar4.f12540y.b(13, 0));
                            yg ygVar5 = yg.this;
                            ygVar5.y3(ygVar5.f12540y.b(7, 0));
                        }
                        break;
                }
            }
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / 10000;
            byte b2 = DateFormat.is24HourFormat(App.c()) ? (byte) 1 : (byte) 0;
            if (yg.this.E != millis || yg.this.F != b2) {
                yg.this.E = millis;
                yg.this.F = b2;
                byte b3 = (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN);
                byte b4 = (byte) (time.month + 1);
                byte b5 = (byte) time.monthDay;
                byte b6 = (byte) time.hour;
                byte b7 = (byte) time.minute;
                if (b2 == 1) {
                    z.k.s(227, 198, 6, 0, 0, 0, 0, 0, 0);
                } else if (b2 == 0) {
                    z.k.s(227, 198, 6, 0, 1, 0, 0, 0, 0);
                }
                z.k.s(227, 198, 6, 1, b3, b4, b5, b6, b7);
            }
            int i2 = u0.b.D;
            if (i2 != 8 && i2 != 10) {
                yg.this.C = 0;
                return;
            }
            yg ygVar = yg.this;
            int i3 = ygVar.C + 1;
            ygVar.C = i3;
            if (i3 > 4) {
                ygVar.u3((byte) -56, u0.b.l3);
                yg.this.C = 0;
            }
        }
    }

    public static /* synthetic */ float f3(yg ygVar, float f2) {
        float f3 = ygVar.G % f2;
        ygVar.G = f3;
        return f3;
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f12540y.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 1;
        otVar.f8833j = 0;
        otVar.f8837n = 0;
        otVar.f8838o = 1;
        otVar.f8832i = 0;
        switch (pt.f9191a) {
            case 1900998:
            case 6422967:
            case 12517831:
                otVar.f8835l = 1;
                if ((a.f.w() == 1920 && a.f.i() == 720) || ((a.f.w() == 1920 && a.f.i() == 860) || (a.f.w() == 2400 && a.f.i() == 896))) {
                    this.f8513a.f8832i = 1;
                }
                break;
            case 6291895:
                otVar.f8835l = 1;
                break;
            case 9830855:
            case 9896391:
            case 9961927:
            case 10289607:
            case 12583367:
            case 13500871:
                otVar.f8835l = 1;
                if ((a.f.w() == 1920 && a.f.i() == 720) || ((a.f.w() == 1920 && a.f.i() == 860) || (a.f.w() == 2400 && a.f.i() == 896))) {
                    this.f8513a.f8832i = 1;
                }
                y0.g.f18105t.a(this.f12531p, 1);
                y0.g.f18096k.a(new g());
                break;
            default:
                otVar.f8835l = 0;
                break;
        }
        u0.c.f17381m.a(this.A, 1);
        st.A(this.D);
        o1.y yVar = w0.e.f17810a;
        yVar.a(this.K, 1);
        o1.y yVar2 = u0.c.f17369a;
        yVar2.a(this.K, 1);
        o1.y yVar3 = u0.c.f17387s;
        yVar3.a(this.K, 1);
        o1.h.f16860a.a(this.J, 1);
        yVar.a(this.f12525j, 1);
        w0.e.f17814e.a(this.f12525j, 1);
        yVar3.a(this.f12524i, 1);
        u0.c.f17383o.a(this.f12524i, 1);
        yVar2.a(this.f12527l, 1);
        st.y(this.f12535t);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        char c2;
        byte b2;
        int[][] iArr;
        byte b3;
        byte b4 = bArr[i2];
        if (b4 == 10) {
            st.j(bArr[i2 + 3], bArr[i2 + 4], (bArr[i2 + 2] & 1) != 1 ? 1 : 0, 480);
        }
        if (b4 == 31) {
            int i4 = i2 + 2;
            st.z0(131, (bArr[i4] >> 0) & 15);
            st.z0(132, (bArr[i4] >> 6) & 1);
            st.z0(133, (bArr[i4] >> 7) & 1);
            int i5 = i2 + 3;
            st.z0(134, (bArr[i5] >> 0) & 1);
            st.z0(135, (bArr[i5] >> 1) & 1);
            st.z0(136, (bArr[i5] >> 2) & 1);
            st.z0(137, (bArr[i5] >> 3) & 1);
            st.z0(138, (bArr[i5] >> 4) & 1);
            st.z0(139, (bArr[i5] >> 5) & 1);
            st.z0(140, bArr[i2 + 4] & 255);
            st.z0(141, (bArr[i2 + 6] & 255) | ((bArr[i2 + 5] << 8) & 65280));
            return;
        }
        if (b4 == 56) {
            st.z0(113, bArr[i2 + 2] & 255);
            int i6 = i2 + 3;
            st.z0(114, (bArr[i6] >> 4) & 15);
            st.z0(115, (bArr[i6] >> 3) & 1);
            st.z0(116, (bArr[i6] >> 2) & 1);
            st.z0(117, (bArr[i6] >> 1) & 1);
            st.z0(118, (bArr[i6] >> 0) & 1);
            int i7 = i2 + 4;
            st.z0(119, (bArr[i7] >> 7) & 1);
            st.z0(120, (bArr[i7] >> 5) & 3);
            st.z0(121, (bArr[i7] >> 4) & 1);
            st.z0(122, (bArr[i7] >> 3) & 1);
            st.z0(123, (bArr[i7] >> 2) & 1);
            st.z0(124, (bArr[i7] >> 0) & 3);
            st.z0(125, bArr[i2 + 5] & 255);
            return;
        }
        if (b4 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b4 == 64) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            if (b5 == 0) {
                int i8 = b6 & 255;
                if (i8 == 6) {
                    l0.b0.l0(3, 0);
                    l0.b0.l0(3, 1);
                    return;
                } else {
                    if (i8 == 7) {
                        l0.b0.l0(4, 0);
                        l0.b0.l0(4, 1);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b4 == 65) {
            int i9 = pt.f9191a;
            if (i9 == 1900998 || i9 == 2556358 || i9 == 9896391) {
                return;
            }
            int i10 = i2 + 3;
            if (this.f12534s != ((bArr[i10] >> 7) & 1)) {
                int i11 = (bArr[i10] >> 7) & 1;
                this.f12534s = i11;
                if (i11 == 1) {
                    st.a(1);
                    c2 = 0;
                } else {
                    c2 = 0;
                    st.a(0);
                }
            } else {
                c2 = 0;
            }
            int[] iArr2 = new int[1];
            iArr2[c2] = bArr[i2 + 2] & 255;
            st.z0(Process.MEDIA_UID, iArr2);
            return;
        }
        switch (b4) {
            case 1:
                if (u0.b.f17352r0 == 0) {
                    int i12 = i2 + 2;
                    if (this.f12520e == ((bArr[i12] >> 2) & 1)) {
                        b2 = 6;
                        if (this.f12521f == ((bArr[i12] >> 6) & 1)) {
                        }
                    } else {
                        b2 = 6;
                    }
                    int i13 = (bArr[i12] >> 2) & 1;
                    this.f12520e = i13;
                    int i14 = (bArr[i12] >> b2) & 1;
                    this.f12521f = i14;
                    if (i13 == 1 || i14 == 1) {
                        if (!this.f12522g && !o1.u.a0()) {
                            this.f12522g = true;
                            st.z0(151, 1);
                            SystemProperties.set("persist.lesc.video.ignore", "true");
                            a.i.a0(400L);
                            o1.u.z();
                            int i15 = (int) (y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f);
                            this.f12523h = y0.f.f18032c;
                            a.f.p().t(LogType.CANBUS, "HandlerSound.volSrc 111 === " + i15 + "------ SrcVolPre === " + this.f12523h);
                            y0.h.t0(i15);
                        }
                        u0.d.C2(0);
                        break;
                    } else if (i13 == 0 && i14 == 0) {
                        if (this.f12522g && o1.u.a0()) {
                            st.z0(151, 0);
                            y0.h.t0(this.f12523h);
                            a.i.a0(350L);
                            SystemProperties.set("persist.lesc.video.ignore", "false");
                        }
                        this.f12522g = false;
                        break;
                    }
                }
                break;
            case 2:
                byte b7 = bArr[i2 + 2];
                byte b8 = bArr[i2 + 3];
                this.f12518c = b7 & 255;
                int i16 = 0;
                while (true) {
                    iArr = this.f12519d;
                    if (i16 < iArr.length) {
                        int i17 = this.f12518c;
                        if (i17 != iArr[i16][0]) {
                            i16++;
                        } else if (i17 != 0) {
                            this.f12517b = i16;
                        }
                    }
                }
                int i18 = this.f12518c;
                if (i18 != 64) {
                    if (i18 != 65) {
                        switch (i18) {
                            case 17:
                                for (int i19 = 0; i19 < (b8 & 255); i19++) {
                                    l0.b0.l0(7, 0);
                                }
                                l0.b0.l0(7, 1);
                                break;
                            case 18:
                                for (int i20 = 0; i20 < (b8 & 255); i20++) {
                                    l0.b0.l0(8, 0);
                                }
                                l0.b0.l0(8, 1);
                                break;
                            case 19:
                                break;
                            case 20:
                                break;
                            default:
                                int i21 = b8 & 255;
                                if (i21 == 1) {
                                    if (i16 < iArr.length) {
                                        l0.b0.l0(iArr[i16][1], 0);
                                    }
                                } else if (i21 == 0) {
                                    int i22 = this.f12517b;
                                    if (i22 < iArr.length && i22 != 255) {
                                        l0.b0.l0(iArr[i22][1], 1);
                                    }
                                    this.f12517b = 255;
                                }
                                break;
                        }
                    }
                    int i23 = 0;
                    int i24 = 0;
                    while (i24 < (b8 & 255)) {
                        l0.b0.l0(80, i23);
                        i24++;
                        i23 = 0;
                    }
                    l0.b0.l0(80, 1);
                }
                for (int i25 = 0; i25 < (b8 & 255); i25++) {
                    l0.b0.l0(81, 0);
                }
                l0.b0.l0(81, 1);
                break;
            case 3:
                int i26 = bArr[i2 + 2] & 255;
                int i27 = bArr[i2 + 3] & 255;
                st.z0(10, (i26 >> 7) & 1);
                st.z0(11, (i26 >> 6) & 1);
                st.z0(12, (i26 >> 5) & 1);
                st.z0(13, (i26 >> 4) & 1);
                st.z0(26, (i26 >> 3) & 1);
                st.z0(62, (i26 >> 2) & 1);
                st.z0(65, (i26 >> 1) & 1);
                st.z0(16, (i26 >> 0) & 1);
                st.z0(18, (i27 >> 7) & 1);
                st.z0(19, (i27 >> 6) & 1);
                st.z0(20, (i27 >> 5) & 1);
                st.z0(49, (i27 >> 4) & 1);
                st.z0(21, i27 & 15);
                int i28 = i2 + 4;
                int i29 = bArr[i28] & 255;
                int i30 = i2 + 5;
                int i31 = bArr[i30] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i29 = bArr[i30] & 255;
                    i31 = bArr[i28] & 255;
                }
                if (i29 == 0) {
                    b3 = 0;
                    st.z0(27, -2);
                } else {
                    b3 = 0;
                    if (i29 == 255) {
                        st.z0(27, -3);
                    } else {
                        st.z0(27, i29);
                    }
                }
                if (i31 == 0) {
                    int[] iArr3 = new int[1];
                    iArr3[b3] = -2;
                    st.z0(28, iArr3);
                } else if (i31 == 255) {
                    int[] iArr4 = new int[1];
                    iArr4[b3] = -3;
                    st.z0(28, iArr4);
                } else {
                    int[] iArr5 = new int[1];
                    iArr5[b3] = i31;
                    st.z0(28, iArr5);
                }
                int[] iArr6 = new int[1];
                int i32 = i2 + 6;
                iArr6[b3] = (bArr[i32] >> 5) & 1;
                st.z0(98, iArr6);
                int[] iArr7 = new int[1];
                iArr7[b3] = (bArr[i32] >> 4) & 1;
                st.z0(99, iArr7);
                int[] iArr8 = new int[1];
                iArr8[b3] = (bArr[i32] >> 3) & 1;
                st.z0(53, iArr8);
                int[] iArr9 = new int[1];
                iArr9[b3] = (bArr[i32] >> 2) & 1;
                st.z0(100, iArr9);
                int[] iArr10 = new int[1];
                iArr10[b3] = (bArr[i32] >> 1) & 1;
                st.z0(101, iArr10);
                int[] iArr11 = new int[1];
                iArr11[b3] = (bArr[i32] >> b3) & 1;
                st.z0(37, iArr11);
                int[] iArr12 = new int[1];
                int i33 = i2 + 7;
                iArr12[b3] = (bArr[i33] >> 6) & 3;
                st.z0(29, iArr12);
                int[] iArr13 = new int[1];
                iArr13[b3] = (bArr[i33] >> 4) & 3;
                st.z0(31, iArr13);
                int[] iArr14 = new int[1];
                iArr14[b3] = (bArr[i33] >> 2) & 3;
                st.z0(30, iArr14);
                int[] iArr15 = new int[1];
                iArr15[b3] = (bArr[i33] >> b3) & 3;
                st.z0(32, iArr15);
                int[] iArr16 = new int[1];
                int i34 = i2 + 8;
                iArr16[b3] = (bArr[i34] >> 7) & 1;
                st.z0(22, iArr16);
                int[] iArr17 = new int[1];
                iArr17[b3] = (bArr[i34] >> 6) & 1;
                st.z0(23, iArr17);
                int[] iArr18 = new int[1];
                iArr18[b3] = (bArr[i34] >> 5) & 1;
                st.z0(24, iArr18);
                int[] iArr19 = new int[1];
                iArr19[b3] = (bArr[i34] >> 4) & 1;
                st.z0(50, iArr19);
                int[] iArr20 = new int[1];
                iArr20[b3] = bArr[i34] & DhcpPacket.DHCP_DOMAIN_NAME;
                st.z0(25, iArr20);
                int[] iArr21 = new int[1];
                int i35 = i2 + 9;
                iArr21[b3] = (bArr[i35] >> 7) & 1;
                st.z0(102, iArr21);
                int[] iArr22 = new int[1];
                iArr22[b3] = (bArr[i35] >> 6) & 1;
                st.z0(103, iArr22);
                int[] iArr23 = new int[1];
                iArr23[b3] = (bArr[i35] >> 5) & 1;
                st.z0(104, iArr23);
                int[] iArr24 = new int[1];
                iArr24[b3] = (bArr[i35] >> 4) & 1;
                st.z0(105, iArr24);
                int[] iArr25 = new int[1];
                iArr25[b3] = (bArr[i35] >> 3) & 1;
                st.z0(106, iArr25);
                int[] iArr26 = new int[1];
                iArr26[b3] = (bArr[i35] >> 2) & 1;
                st.z0(107, iArr26);
                int[] iArr27 = new int[1];
                iArr27[b3] = (bArr[i35] >> 1) & 1;
                st.z0(108, iArr27);
                int[] iArr28 = new int[1];
                iArr28[b3] = (bArr[i35] >> b3) & 1;
                st.z0(109, iArr28);
                break;
            case 4:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
                break;
            case 5:
                int i36 = i2 + 2;
                int i37 = bArr[i36] & 255;
                int i38 = i2 + 3;
                int i39 = bArr[i38] & 255;
                int i40 = i2 + 4;
                int i41 = bArr[i40] & 255;
                int i42 = i2 + 5;
                int i43 = bArr[i42] & 255;
                if (i37 == 0 && i39 == 0 && i41 == 0 && i43 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i37 || l0.c0.f13058h != i39 || l0.c0.f13059i != i41 || l0.c0.f13060j != i43) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i37;
                l0.c0.f13058h = i39;
                l0.c0.f13059i = i41;
                l0.c0.f13060j = i43;
                u0.d.D2(l0.c0.E0(bArr[i36] & 255));
                u0.d.E2(l0.c0.E0(bArr[i38] & 255));
                u0.d.F2(l0.c0.E0(bArr[i40] & 255));
                u0.d.G2(l0.c0.E0(bArr[i42] & 255));
                break;
            case 6:
                int i44 = bArr[i2 + 2] & 255;
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (i44 >> 6) & 1);
                    st.z0(1, (i44 >> 7) & 1);
                } else {
                    st.z0(2, (i44 >> 7) & 1);
                    st.z0(1, (i44 >> 6) & 1);
                }
                st.z0(4, (i44 >> 5) & 1);
                st.z0(3, (i44 >> 4) & 1);
                st.z0(5, (i44 >> 3) & 1);
                st.z0(0, (i44 >> 2) & 1);
                break;
            default:
                switch (b4) {
                    case 52:
                        byte b9 = bArr[i2 + 2];
                        if (b9 == 0) {
                            st.z0(152, ((bArr[i2 + 3] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                            st.z0(153, (16711680 & (bArr[i2 + 6] << 16)) | ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
                            st.z0(154, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 10] & 255));
                            st.z0(155, (bArr[i2 + 12] & 255) | ((bArr[i2 + 11] << 8) & 65280));
                            break;
                        } else if (b9 == 1) {
                            st.z0(156, ((bArr[i2 + 3] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                            st.z0(157, (16711680 & (bArr[i2 + 6] << 16)) | ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
                            st.z0(158, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 10] & 255));
                            st.z0(159, (bArr[i2 + 12] & 255) | ((bArr[i2 + 11] << 8) & 65280));
                            break;
                        }
                        break;
                    case 53:
                        int i45 = i2 + 6;
                        int i46 = i2 + 7;
                        st.z0(110, ((bArr[i45] << 8) & 65280) | (bArr[i46] & 255));
                        st.z0(1032, ((bArr[i45] << 8) & 65280) | (bArr[i46] & 255));
                        int i47 = i2 + 8;
                        if ((bArr[i47] & 255) == 0) {
                            u0.d.A3(0);
                        } else {
                            u0.d.B3(SystemProperties.getInt("persist.fyt.temperature", 0) == 1 ? ((((bArr[i47] & 255) * 9) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) | 268435456) & (-1) : ((bArr[i47] & 255) * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                        }
                        if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                            int i48 = i2 + 2;
                            l0.c0.b((bArr[i48] >> 5) & 1, (bArr[i48] >> 4) & 1, 0);
                        } else {
                            int i49 = i2 + 2;
                            l0.c0.a((bArr[i49] >> 5) & 1, (bArr[i49] >> 4) & 1, 0);
                        }
                        st.z0(111, (16711680 & (bArr[i2 + 10] << 16)) | ((bArr[i2 + 9] << 24) & (-16777216)) | ((bArr[i2 + 11] << 8) & 65280) | ((bArr[i2 + 12] << 0) & 255));
                        int i50 = i2 + 4;
                        int i51 = i2 + 5;
                        st.z0(150, ((bArr[i50] << 8) & 65280) | (bArr[i51] & 255));
                        o1.x.C(pt.f9201f, 1049, new int[]{5, (bArr[i51] & 255) | ((bArr[i50] << 8) & 65280)}, null, null);
                        break;
                    case 54:
                        int i52 = i2 + 2;
                        st.z0(142, bArr[i52] & 255);
                        int i53 = i2 + 3;
                        st.z0(143, bArr[i53] & 255);
                        int i54 = i2 + 4;
                        st.z0(144, bArr[i54] & 255);
                        int i55 = i2 + 5;
                        st.z0(145, bArr[i55] & 255);
                        st.z0(146, bArr[i2 + 6] & 255);
                        st.z0(147, bArr[i2 + 7] & 255);
                        int i56 = i2 + 8;
                        st.z0(148, bArr[i56] & 255);
                        st.z0(149, bArr[i2 + 9] & 255);
                        int i57 = bArr[i56] & 255;
                        if (i57 == 0 || i57 == 1) {
                            o1.x[] xVarArr = pt.f9201f;
                            int i58 = ((i57 & 15) << 12) & BatteryStats.HistoryItem.STATE_DATA_CONNECTION_MASK;
                            o1.x.C(xVarArr, 1049, new int[]{8, (bArr[i52] & 255) | i58 | 256}, null, null);
                            o1.x.C(xVarArr, 1049, new int[]{8, (bArr[i53] & 255) | i58 | 512}, null, null);
                            o1.x.C(xVarArr, 1049, new int[]{8, i58 | 768 | (bArr[i54] & 255)}, null, null);
                            o1.x.C(xVarArr, 1049, new int[]{8, (bArr[i55] & 255) | i58 | 1024}, null, null);
                            break;
                        } else if (i57 == 2) {
                            o1.x[] xVarArr2 = pt.f9201f;
                            int i59 = ((i57 & 15) << 12) & BatteryStats.HistoryItem.STATE_DATA_CONNECTION_MASK;
                            o1.x.C(xVarArr2, 1049, new int[]{8, ((bArr[i52] & 255) * 4) | i59 | 256}, null, null);
                            o1.x.C(xVarArr2, 1049, new int[]{8, i59 | 512 | ((bArr[i53] & 255) * 4)}, null, null);
                            o1.x.C(xVarArr2, 1049, new int[]{8, ((bArr[i54] & 255) * 4) | i59 | 768}, null, null);
                            o1.x.C(xVarArr2, 1049, new int[]{8, ((bArr[i55] & 255) * 4) | i59 | 1024}, null, null);
                            break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f12540y.j();
        u0.c.f17381m.d(this.A);
        l0.b0.p0(this.B);
        st.r0(this.D);
        o1.y yVar = w0.e.f17810a;
        yVar.d(this.K);
        o1.y yVar2 = u0.c.f17369a;
        yVar2.d(this.K);
        o1.y yVar3 = u0.c.f17387s;
        yVar3.d(this.K);
        o1.h.f16860a.d(this.J);
        yVar.d(this.f12525j);
        w0.e.f17814e.d(this.f12525j);
        yVar3.d(this.f12524i);
        u0.c.f17383o.d(this.f12524i);
        yVar2.d(this.f12527l);
        st.p0(this.f12535t);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 160) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (T2(iArr, 2)) {
                int i3 = iArr[0] & 255;
                if (i3 == 18) {
                    x3(iArr[1]);
                    return;
                }
                if (i3 == 248) {
                    v3(iArr[1]);
                    return;
                }
                if (i3 == 250) {
                    w3(iArr[1]);
                    return;
                } else if (i3 != 254) {
                    z.k.s(227, 198, 2, iArr[0], iArr[1]);
                    return;
                } else {
                    y3(iArr[1]);
                    return;
                }
            }
            return;
        }
        if (i2 == 1) {
            if (T2(iArr, 2)) {
                z.k.s(227, 168, 2, iArr[0], iArr[1]);
            }
        } else if (i2 == 2) {
            if (T2(iArr, 5)) {
                z.k.s(227, 167, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
            }
        } else if (i2 != 3) {
            if (i2 != 1005) {
                return;
            }
            z.k.s(227, 201, 1, iArr[0] + 1);
        } else if (T2(iArr, 2)) {
            z.k.s(227, 130, 3, iArr[0], iArr[1], 0);
        }
    }

    public final void a3(boolean z2) {
        if (u0.b.f17301a0 == 0) {
            return;
        }
        n1.b bVarP = a.f.p();
        LogType logType = LogType.CANBUS;
        bVarP.t(logType, "flag 1111111=== " + z2);
        if (this.f12528m == z2) {
            return;
        }
        this.f12528m = z2;
        a.f.p().t(logType, "SoundChangeTo 222222=== " + this.f12528m);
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

    public final void u3(byte b2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int length = str.length() <= 9 ? str.length() : 9;
        int i2 = length * 2;
        int[] iArr = new int[i2 + 4];
        iArr[0] = 227;
        iArr[1] = b2;
        iArr[2] = i2 + 1;
        iArr[3] = 17;
        for (int i3 = 0; i3 < length; i3++) {
            int iCodePointAt = str.codePointAt(i3);
            int i4 = i3 << 1;
            iArr[i4 + 5] = (iCodePointAt >> 8) & 255;
            iArr[i4 + 4] = iCodePointAt & 255;
        }
        z.k.s(iArr);
    }

    public final void v3(int i2) {
        st.z0(130, i2);
        O = i2;
        int iB = this.f12540y.b(2, 0);
        int i3 = O;
        if (iB != i3) {
            this.f12540y.g(2, i3);
        }
    }

    public final void w3(int i2) {
        st.z0(128, i2);
        M = i2;
        int iB = this.f12540y.b(13, 0);
        int i3 = M;
        if (iB != i3) {
            this.f12540y.g(13, i3);
        }
    }

    public final void x3(int i2) {
        st.z0(127, i2);
        z.k.s(227, 198, 2, 18, i2);
        L = i2;
        int iB = this.f12540y.b(1, 0);
        int i3 = L;
        if (iB != i3) {
            this.f12540y.g(1, i3);
        }
    }

    public final void y3(int i2) {
        st.z0(129, i2);
        N = i2;
        f1.q qVarE = f1.o.g().e(15);
        if (qVarE != null && (qVarE instanceof f1.l)) {
            int i3 = N;
            if (i3 == 0) {
                ((f1.l) qVarE).d0(-1);
            } else if (i3 == 1) {
                ((f1.l) qVarE).d0(222);
            } else if (i3 == 2) {
                ((f1.l) qVarE).d0(218);
            } else if (i3 == 3) {
                ((f1.l) qVarE).d0(219);
            }
        }
        int iB = this.f12540y.b(7, 0);
        int i4 = N;
        if (iB != i4) {
            this.f12540y.g(7, i4);
        }
    }
}
