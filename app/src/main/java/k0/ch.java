package k0;

import android.bluetooth.BluetoothClass;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.Process;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import com.syu.jni.ToolsJni;
import java.util.Locale;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class ch extends nt implements o1.q {
    public static int A0 = 0;
    public static int B0 = 0;
    public static int C0 = 0;
    public static int D0 = 255;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static int f4070k0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static int f4071l0 = 0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static int f4072m0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static int f4073n0 = 0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static int f4074o0 = 20;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static int f4075p0 = 36;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static int f4076q0 = 1;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static int f4077r0 = 0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static int f4078s0 = 0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static int f4079t0 = 0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static int f4080u0 = 0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static int f4081v0 = 0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static int f4082w0 = 50;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static int f4083x0 = 128;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static int f4084y0 = 128;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static int f4085z0 = 128;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4099h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4106l;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public j f4117w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[][] f4087b = new int[15][];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[][] f4089c = new int[5][];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4091d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4093e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4095f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4097g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4101i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[][] f4103j = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 2}, new int[]{6, 12}, new int[]{7, 13}, new int[]{8, 18}, new int[]{9, 26}, new int[]{10, 5}, new int[]{11, 32}, new int[]{12, 33}, new int[]{13, 34}, new int[]{14, 35}, new int[]{15, 1}, new int[]{17, 54}, new int[]{18, 5}, new int[]{19, 3}, new int[]{20, 4}, new int[]{21, 6}, new int[]{22, 29}, new int[]{23, 31}, new int[]{24, 30}, new int[]{25, 62}, new int[]{129, 7}, new int[]{130, 8}, new int[]{131, 3}, new int[]{132, 4}, new int[]{133, 3}, new int[]{134, 4}, new int[]{135, 25}, new int[]{136, 2}, new int[]{137, 74}, new int[]{138, 58}, new int[]{139, 55}, new int[]{140, 16}};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[][] f4105k = {new int[]{1, 7}, new int[]{2, 8}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{19, 3}, new int[]{20, 4}, new int[]{21, 21}, new int[]{22, 52}, new int[]{23, 22}, new int[]{24, 38}, new int[]{25, 3}, new int[]{26, 4}, new int[]{27, 1}, new int[]{28, 75}, new int[]{29, 74}, new int[]{30, 64}, new int[]{135, 12}};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4107m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[][] f4108n = {new int[]{1, 75}, new int[]{2, 74}, new int[]{3, 74}, new int[]{4, 53}, new int[]{5, 1}, new int[]{6, 2}, new int[]{7, 9}, new int[]{8, 58}, new int[]{9, 25}, new int[]{16, 38}, new int[]{17, 62}};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final byte[] f4109o = new byte[1024];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4110p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4111q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4112r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4113s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4114t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4115u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4116v = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Runnable f4118x = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4119y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4120z = 0;
    public Runnable A = new b();
    public int B = 0;
    public boolean C = false;
    public Runnable D = new c();
    public boolean E = false;
    public boolean F = false;
    public Runnable G = new d();
    public int H = 0;
    public Runnable I = new e();
    public Runnable J = new f();
    public o1.g0 K = new o1.g0(getClass().getSimpleName(), 32);
    public final int L = 1;
    public final int M = 8;
    public final int N = 9;
    public final int O = 10;
    public final int P = 11;
    public final int Q = 2;
    public final int R = 3;
    public final int S = 4;
    public final int T = 5;
    public final int U = 15;
    public final int V = 18;
    public final int W = 19;
    public final int X = 20;
    public final int Y = 21;
    public final int Z = 22;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f4086a0 = 23;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f4088b0 = 24;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f4090c0 = 25;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f4092d0 = 26;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f4094e0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Runnable f4096f0 = new g();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Runnable f4098g0 = new h();

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f4100h0 = 0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Runnable f4102i0 = new i();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f4104j0 = -1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.f17361w;
            if (i2 == 0) {
                st.z0(139, 0);
            } else {
                if (i2 != 1) {
                    return;
                }
                st.z0(139, 1);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ch.this.f4120z = y0.f.Q0;
            a.f.p().t(LogType.CANBUS, "mCarSendNaviSound DataSound.sNaviSoundOn= " + y0.f.Q0 + "---- caruitype =   " + ch.this.f4115u);
            if (u0.b.D == 13) {
                ch.this.c3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                return;
            }
            ch chVar = ch.this;
            if (chVar.E) {
                chVar.c3(false);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ch chVar = ch.this;
            int i2 = chVar.B;
            int i3 = u0.b.m4;
            if (i2 != i3) {
                chVar.B = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    chVar.c3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (chVar.E) {
                    chVar.c3(false);
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 13 || o1.u.S(a.b.Q)) {
                int i2 = h0.c.E;
                if (i2 == 3 || i2 == 4 || i2 == 5) {
                    ch.this.c3(true);
                } else {
                    ch.this.c3(false);
                }
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = pt.f9191a;
            if ((i2 == 12648900 || i2 == 16253383 || i2 == 2621894 || i2 == 4915655 || i2 == 8585672 || i2 == 4587975 || i2 == 4719047 || i2 == 5505479 || i2 == 1114567 || i2 == 1180103) && (st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18"))) {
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
            }
            l0.b0.b(ch.this.J);
            ch.this.H = 5;
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            ch chVar = ch.this;
            int i3 = chVar.H - 1;
            chVar.H = i3;
            if (i3 <= 0) {
                l0.b0.p0(chVar.J);
                ch.this.H = 6;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            z.k.s(227, -112, 2, 40, 0);
            ch chVar2 = ch.this;
            chVar2.M3(chVar2.K.b(5, 0));
            ch chVar3 = ch.this;
            chVar3.L3(chVar3.K.b(24, 0));
            ch chVar4 = ch.this;
            chVar4.J3(chVar4.K.b(26, 255));
            if (u0.b.f17301a0 == 1) {
                switch (pt.f9191a) {
                    case 5112263:
                    case 5177799:
                    case 5243335:
                    case 5308871:
                    case 5505479:
                        ch chVar5 = ch.this;
                        chVar5.N3(chVar5.K.b(25, 0));
                        z.k.q(106, -1, 0, 0, 105);
                        break;
                }
                switch (pt.f9191a) {
                    case 65991:
                    case 4653512:
                    case 5243333:
                    case 14287303:
                        if (ch.D0 == 255) {
                            z.k.s(227, -125, 2, 39, 8);
                        }
                        break;
                    case 131527:
                    case 3604935:
                    case 3670471:
                    case 5112263:
                    case 5243335:
                    case 6554056:
                    case 8126903:
                    case 10092999:
                    case 10879431:
                    case 12059080:
                    case 12976584:
                    case 14942662:
                    case 15204806:
                    case 16318918:
                        if (ch.D0 == 255) {
                            z.k.s(227, -125, 2, 39, 0);
                        }
                        break;
                    case 197063:
                    case 3736007:
                    case 4194759:
                    case 4784583:
                    case 5177799:
                    case 5308871:
                    case 6619592:
                    case 8192439:
                    case 10158535:
                    case 12124616:
                    case 13042120:
                    case 16187846:
                    case 16253382:
                    case 16384454:
                        if (ch.D0 == 255) {
                            z.k.s(227, -125, 2, 39, 1);
                        }
                        break;
                    case 1114567:
                    case 1180103:
                    case 2621894:
                    case 4587975:
                    case 4719047:
                    case 4915655:
                    case 5505479:
                    case 8585672:
                    case 12648900:
                    case 16253383:
                        ch chVar6 = ch.this;
                        chVar6.S3(chVar6.K.b(15, 0));
                        ch chVar7 = ch.this;
                        chVar7.I3(chVar7.K.b(18, 0), ch.this.K.b(19, 50), ch.this.K.b(20, 128), ch.this.K.b(21, 128), ch.this.K.b(22, 128));
                        int i4 = pt.f9191a;
                        if (i4 != 1114567) {
                            if (i4 == 1180103 || i4 == 4587975 || i4 == 5505479) {
                                if (ch.D0 == 255) {
                                    z.k.s(227, -125, 2, 39, 1);
                                }
                            } else if (i4 == 4915655 || i4 == 8585672) {
                                if (ch.D0 == 255) {
                                    z.k.s(227, -125, 2, 39, 8);
                                }
                            } else if (i4 == 16253383) {
                                ch chVar8 = ch.this;
                                chVar8.R3(chVar8.K.b(10, 20));
                                ch chVar9 = ch.this;
                                chVar9.G3(chVar9.K.b(11, 36));
                            } else if (st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18")) {
                                ch chVar10 = ch.this;
                                chVar10.H3(chVar10.K.b(2, 1));
                                ch chVar11 = ch.this;
                                chVar11.F3(chVar11.K.b(3, 0));
                                ch chVar12 = ch.this;
                                chVar12.R3(chVar12.K.b(10, 20));
                                ch chVar13 = ch.this;
                                chVar13.G3(chVar13.K.b(11, 36));
                                if (o1.u.S(a.b.Q)) {
                                    i2 = 4;
                                } else {
                                    i2 = 4;
                                    z.k.s(227, 227, 1, 0);
                                    y0.h.u0(ch.f4075p0);
                                }
                                ch chVar14 = ch.this;
                                chVar14.Q3(chVar14.K.b(i2, 0));
                                if (ch.this.K.b(8, 0) != 0 && SystemProperties.getInt("persist.sys.width", 0) != ch.this.K.b(8, 0)) {
                                    SystemProperties.set("persist.sys.width", String.format(Locale.US, "%d", Integer.valueOf(ch.this.K.b(8, 0))));
                                }
                                ch chVar15 = ch.this;
                                chVar15.P3(chVar15.K.b(8, 0));
                                if (ch.this.K.b(9, 0) != 0 && SystemProperties.getInt("persist.sys.height", 0) != ch.this.K.b(9, 0)) {
                                    SystemProperties.set("persist.sys.height", String.format(Locale.US, "%d", Integer.valueOf(ch.this.K.b(9, 0))));
                                }
                                ch chVar16 = ch.this;
                                chVar16.O3(chVar16.K.b(9, 0));
                                ch chVar17 = ch.this;
                                chVar17.K3(chVar17.K.b(23, 0));
                            }
                        } else if (ch.D0 == 255) {
                            z.k.s(227, -125, 2, 39, 0);
                        }
                        break;
                    case 3211719:
                    case 10551751:
                        if (ch.D0 == 255) {
                            z.k.s(227, -125, 2, 39, 3);
                        }
                        break;
                    case 3473863:
                        if (ch.D0 == 255) {
                            z.k.s(227, -125, 2, 39, 16);
                        }
                        break;
                    case 3539399:
                        if (ch.D0 == 255) {
                            z.k.s(227, -125, 2, 39, 17);
                        }
                        break;
                    case 4522440:
                    case 12714436:
                        if (ch.D0 == 255) {
                            z.k.s(227, -125, 2, 39, 6);
                        }
                        break;
                    case 4587976:
                    case 5177797:
                    case 14221767:
                    case 15073734:
                        if (ch.D0 == 255) {
                            z.k.s(227, -125, 2, 39, 7);
                        }
                        break;
                    case 6619590:
                        ch.U3(new byte[]{46, -127, 1, 1, 0});
                        break;
                    case 8126917:
                        z.k.s(227, -30, 1, 106);
                        break;
                    case 8192453:
                        z.k.s(227, -30, 1, 107);
                        break;
                }
            }
            ch chVar18 = ch.this;
            if (chVar18.f4116v) {
                chVar18.T3(chVar18.K.b(1, 0));
                if (u0.b.f17301a0 == 1) {
                    ch.this.B3(1);
                } else {
                    ch.this.B3(0);
                }
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.D;
            int i3 = ch.this.f4094e0;
            if (i2 != i3) {
                if (i3 == 13 && (st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18"))) {
                    if (ch.f4076q0 != 0) {
                        z.k.s(227, 131, 2, 42, 6);
                        a.i.a0(50L);
                        z.k.s(227, 131, 2, 42, 6);
                        a.i.a0(50L);
                        z.k.s(227, 131, 2, 42, 6);
                        a.i.a0(50L);
                        z.k.s(227, 131, 2, 42, 6);
                        a.i.a0(50L);
                        z.k.s(227, 131, 2, 42, 6);
                    }
                    y0.h.u0(ch.f4075p0);
                    ch chVar = ch.this;
                    if (chVar.E) {
                        chVar.c3(false);
                    }
                }
                ch.this.f4094e0 = u0.b.D;
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            byte b2 = (byte) time.hour;
            byte b3 = (byte) time.minute;
            byte b4 = DateFormat.is24HourFormat(App.c()) ? (byte) 1 : (byte) 0;
            if (b2 > 12) {
                b2 = (byte) (b2 - 12);
            }
            z.k.s(227, 133, 6, 0, 0, 0, b2, b3, 0);
            int i2 = pt.f9191a;
            if (i2 == 4063687 || i2 == 4129223 || i2 == 4719047) {
                ch.U3(new byte[]{90, -91, 10, -53, 0, b2, b3, 0, 0, b4, 0, 0, 0, 0, 0});
            }
            switch (pt.f9191a) {
                case 5112263:
                case 5177799:
                case 5243335:
                case 5308871:
                case 5505479:
                    z.k.q(106, -1, 0, 0, 105);
                    break;
            }
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17352r0 == 0) {
                ch chVar = ch.this;
                int i2 = chVar.f4093e;
                if (i2 >= 0) {
                    chVar.f4093e = i2 - 1;
                }
                if (chVar.f4093e == 0) {
                    int i3 = chVar.f4091d;
                    if (i3 == 1) {
                        if (!o1.u.a0()) {
                            st.z0(164, 1);
                            SystemProperties.set("persist.lesc.video.ignore", "true");
                            a.i.a0(200L);
                            ch.this.f4095f = true;
                            o1.u.z();
                            float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                            ch.this.f4097g = y0.f.f18032c;
                            y0.h.t0((int) f2);
                        }
                    } else if (i3 == 0) {
                        if (chVar.f4095f && o1.u.a0()) {
                            st.z0(164, 0);
                            y0.h.t0(ch.this.f4097g);
                            a.i.a0(100L);
                            a.i.a0(350L);
                            SystemProperties.set("persist.lesc.video.ignore", "false");
                        }
                        ch.this.f4095f = false;
                    }
                }
            }
            ch chVar2 = ch.this;
            int i4 = chVar2.f4100h0 + 1;
            chVar2.f4100h0 = i4;
            if (i4 > 2) {
                chVar2.f4100h0 = 0;
                if (o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                    z.k.s(227, 144, 2, 53, 0);
                }
            }
        }
    }

    public class j extends BroadcastReceiver {
        public j() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("com.syu.canbus.fb.click".equals(intent.getAction())) {
                try {
                    z.k.s(227, 132, 2, 96, 0);
                    z.k.s(1, 12, 7);
                    switch (pt.f9191a) {
                        case 5112263:
                        case 5177799:
                        case 5243335:
                        case 5308871:
                        case 5505479:
                            if (ch.this.f4113s != 0) {
                                z.k.q(101, -1, 0, 0, 100);
                            } else {
                                z.k.q(103, -1, 0, 0, 102);
                            }
                            break;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        public /* synthetic */ j(ch chVar, a aVar) {
            this();
        }
    }

    public static void U3(byte[] bArr) {
        int i2 = pt.f9191a;
        int i3 = 1;
        if (i2 == 4129223 || i2 == 4063687 || i2 == 4719047) {
            if (bArr == null || bArr.length <= 2) {
                return;
            }
            int length = bArr.length - 1;
            byte b2 = bArr[0];
            while (i3 <= length) {
                b2 = (byte) (b2 + bArr[i3]);
                i3++;
            }
            bArr[length] = (byte) (b2 & 255);
            z.k.q(bArr);
            a.f.p().t(LogType.CANBUS, "OBD Write--> " + o1.b0.d(bArr, 0, bArr.length));
            return;
        }
        if (bArr == null || bArr.length <= 2) {
            return;
        }
        int length2 = bArr.length - 1;
        byte b3 = 0;
        while (i3 <= length2) {
            b3 = (byte) (b3 + bArr[i3]);
            i3++;
        }
        bArr[length2] = (byte) (b3 ^ 255);
        z.k.q(bArr);
        a.f.p().t(LogType.CANBUS, "OBD Write--> " + o1.b0.d(bArr, 0, bArr.length));
    }

    public final void B3(int i2) {
        if (i2 != 0) {
            i2 = 1;
        }
        z.k.s(227, 132, 2, 8, i2);
    }

    public final void C3(int i2, int i3) {
        z.k.s(227, -32, 2, (byte) i2, (byte) i3);
    }

    public final void D3() {
        int i2 = pt.f9191a;
        if (i2 == 5243335 || i2 == 5308871 || i2 == 5505479) {
            if (st.j0().equals("com.syu.carinfo.air.Air_Activity_LZ_Haites_Toyota_UI")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.air.Air_Activity_LZ_Haites_Toyota_UI");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
            return;
        }
        if (st.j0().equals("com.syu.carinfo.air.Air_Activity_WC_YL_Toyota_UI")) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.setClassName("com.syu.canbus", "com.syu.carinfo.air.Air_Activity_WC_YL_Toyota_UI");
        intent2.addCategory(Intent.CATEGORY_DEFAULT);
        intent2.setFlags(268435456);
        App.c().startActivity(intent2);
    }

    public final void E3(int i2, int i3) {
        z.k.s(227, -125, 2, (byte) i2, (byte) i3);
    }

    public final void F3(int i2) {
        st.z0(144, i2);
        f4077r0 = i2;
        if (i2 == 0) {
            z.k.s(227, 131, 2, 39, 4);
        } else if (i2 == 1) {
            z.k.s(227, 131, 2, 39, 5);
        } else if (i2 == 2) {
            z.k.s(227, 131, 2, 39, 7);
        } else if (i2 == 3) {
            z.k.s(227, 131, 2, 39, 8);
        }
        int iB = this.K.b(3, 1);
        int i3 = f4077r0;
        if (iB != i3) {
            this.K.g(3, i3);
        }
    }

    public final void G3(int i2) {
        st.z0(145, i2);
        f4075p0 = i2;
        int iB = this.K.b(11, 36);
        int i3 = f4075p0;
        if (iB != i3) {
            this.K.g(11, i3);
        }
    }

    public final void H3(int i2) {
        st.z0(143, i2);
        f4076q0 = i2;
        int iB = this.K.b(2, 1);
        int i3 = f4076q0;
        if (iB != i3) {
            this.K.g(2, i3);
        }
    }

    public final void I3(int i2, int i3, int i4, int i5, int i6) {
        st.z0(153, i2);
        st.z0(154, i3);
        st.z0(155, i4);
        st.z0(156, i5);
        st.z0(157, i6);
        z.k.s(227, 153, 5, i2, i3, i4, i5, i6);
        f4081v0 = i2;
        int iB = this.K.b(18, 0);
        int i7 = f4081v0;
        if (iB != i7) {
            this.K.g(18, i7);
        }
        f4082w0 = i3;
        int iB2 = this.K.b(19, 0);
        int i8 = f4082w0;
        if (iB2 != i8) {
            this.K.g(19, i8);
        }
        f4083x0 = i4;
        int iB3 = this.K.b(20, 0);
        int i9 = f4083x0;
        if (iB3 != i9) {
            this.K.g(20, i9);
        }
        f4084y0 = i5;
        int iB4 = this.K.b(21, 0);
        int i10 = f4084y0;
        if (iB4 != i10) {
            this.K.g(21, i10);
        }
        f4085z0 = i6;
        int iB5 = this.K.b(22, 0);
        int i11 = f4085z0;
        if (iB5 != i11) {
            this.K.g(22, i11);
        }
    }

    public final void J3(int i2) {
        st.z0(162, i2);
        D0 = i2;
        if (i2 != 255) {
            z.k.s(227, -125, 2, 39, i2);
        }
        int iB = this.K.b(26, 255);
        int i3 = D0;
        if (iB != i3) {
            this.K.g(26, i3);
        }
    }

    public final void K3(int i2) {
        st.z0(160, i2);
        A0 = i2;
        if (this.K.b(23, 0) != A0) {
            SystemProperties.set("persist.sys.allscreenon", String.format(Locale.US, "%d", Integer.valueOf(A0)));
            this.K.g(23, A0);
        }
    }

    public final void L3(int i2) {
        st.z0(161, i2);
        B0 = i2;
        int iB = this.K.b(24, 0);
        int i3 = B0;
        if (iB != i3) {
            this.K.g(24, i3);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    public final void M3(int i2) {
        st.z0(148, i2);
        f4079t0 = i2;
        z.k.s(227, 132, 2, 97, i2);
        int iB = this.K.b(5, 0);
        int i3 = f4079t0;
        if (iB != i3) {
            this.K.g(5, i3);
        }
    }

    public final void N3(int i2) {
        st.z0(163, i2);
        C0 = i2;
        if (i2 == 1) {
            Intent intent = new Intent("android.fyt.screenbutton.CanbusShow");
            intent.setPackage("com.fyt.screenbutton");
            App.c().startService(intent);
        } else if (i2 == 0) {
            Intent intent2 = new Intent("android.fyt.screenbutton.CanbusHide");
            intent2.setPackage("com.fyt.screenbutton");
            App.c().startService(intent2);
        }
        int iB = this.K.b(25, 0);
        int i3 = C0;
        if (iB != i3) {
            this.K.g(25, i3);
        }
    }

    public final void O3(int i2) {
        st.z0(141, 65535 & i2);
        f4073n0 = i2;
        if (this.K.b(9, 0) != f4073n0) {
            SystemProperties.set("persist.sys.height", String.format(Locale.US, "%d", Integer.valueOf(f4073n0)));
            this.K.g(9, f4073n0);
        }
    }

    public final void P3(int i2) {
        st.z0(140, 65535 & i2);
        f4072m0 = i2;
        if (this.K.b(8, 0) != f4072m0) {
            SystemProperties.set("persist.sys.width", String.format(Locale.US, "%d", Integer.valueOf(f4072m0)));
            this.K.g(8, f4072m0);
        }
    }

    public final void Q3(int i2) {
        st.z0(147, i2);
        f4078s0 = i2;
        int iB = this.K.b(4, 0);
        int i3 = f4078s0;
        if (iB != i3) {
            this.K.g(4, i3);
        }
    }

    public final void R3(int i2) {
        st.z0(142, i2);
        f4074o0 = i2;
        int iB = this.K.b(10, 20);
        int i3 = f4074o0;
        if (iB != i3) {
            this.K.g(10, i3);
        }
    }

    @Override // k0.nt
    public void S2() {
        this.K.a();
        u0.c.f17381m.a(this.I, 1);
        st.A(this.f4098g0);
        l0.b0.a(this.f4102i0);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8835l = 0;
        T3(this.K.b(1, 0));
        switch (pt.f9191a) {
            case 1114567:
            case 1180103:
            case 2621894:
            case 4587975:
            case 4719047:
            case 4915655:
            case 5505479:
            case 8585672:
            case 12648900:
            case 16253383:
                this.f8513a.f8835l = 1;
                u0.c.f17369a.a(this.f4096f0, 1);
                if (st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18")) {
                    y0.g.f18105t.a(this.A, 1);
                    u0.c.G.a(this.D, 1);
                    h0.d.f2523a.a(this.G, 1);
                    u0.c.f17394z.a(this.f4118x, 1);
                }
                break;
            case 4522440:
            case 12714436:
                this.f8513a.f8835l = 1;
                break;
            case 7340471:
                this.f8513a.f8825b = 1;
                break;
            case 8126917:
            case 8192453:
                l0.b0.o0(this.f4102i0);
                st.r0(this.f4098g0);
                break;
        }
        ot otVar2 = this.f8513a;
        otVar2.f8832i = 1;
        switch (pt.f9191a) {
            case 2621894:
            case 3211719:
            case 3670471:
            case 3736007:
            case 4587975:
            case 10092999:
            case 10158535:
            case 10551751:
            case 14877126:
            case 14942662:
            case 16253382:
            case 16318918:
            case 16384454:
                otVar2.f8832i = 0;
                break;
        }
        this.f4117w = new j(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.syu.canbus.fb.click");
        App.c().registerReceiver(this.f4117w, intentFilter);
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
            if (a.f.w() == 1080) {
                this.f8513a.f8832i = 1;
            }
        }
    }

    public final void S3(int i2) {
        st.z0(165, i2);
        f4080u0 = i2;
        if (i2 == 1) {
            SystemProperties.set("persist.fyt.androictrldvoice", "1");
        } else {
            SystemProperties.set("persist.fyt.androictrldvoice", "0");
        }
        int iB = this.K.b(15, 0);
        int i3 = f4080u0;
        if (iB != i3) {
            this.K.g(15, i3);
        }
    }

    public final void T3(int i2) {
        f4071l0 = i2;
        st.z0(136, i2);
        int iB = this.K.b(1, 0);
        int i3 = f4071l0;
        if (iB != i3) {
            this.K.g(1, i3);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int[][] iArr2;
        int i5;
        int i6;
        int[][] iArr3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        int i15;
        int i16;
        if (bArr[i2 + 1] == 49 && ((i11 = pt.f9191a) == 4063687 || i11 == 4129223 || i11 == 4719047)) {
            int i17 = i2 + 2;
            st.z0(10, (bArr[i17] >> 6) & 1);
            st.z0(53, (bArr[i17] >> 5) & 1);
            st.z0(42, (bArr[i17] >> 4) & 1);
            st.z0(13, (bArr[i17] >> 3) & 1);
            st.z0(92, (bArr[i17] >> 1) & 1);
            st.z0(37, (bArr[i17] >> 0) & 1);
            int i18 = i2 + 3;
            st.z0(67, (bArr[i18] >> 7) & 1);
            st.z0(11, (bArr[i18] >> 6) & 1);
            st.z0(12, (bArr[i18] >> 4) & 1);
            st.z0(54, (bArr[i18] >> 3) & 1);
            st.z0(14, (bArr[i18] >> 2) & 1);
            st.z0(52, (bArr[i18] >> 1) & 1);
            st.z0(34, (bArr[i18] >> 0) & 1);
            int i19 = i2 + 4;
            st.z0(43, (bArr[i19] >> 7) & 1);
            st.z0(16, (bArr[i19] >> 5) & 1);
            st.z0(65, (bArr[i19] >> 4) & 1);
            st.z0(30, (bArr[i19] >> 2) & 3);
            st.z0(29, (bArr[i19] >> 0) & 3);
            int i20 = i2 + 5;
            st.z0(32, (bArr[i20] >> 6) & 3);
            st.z0(31, (bArr[i20] >> 4) & 3);
            st.z0(75, (bArr[i20] >> 2) & 1);
            st.z0(80, (bArr[i20] >> 1) & 1);
            int i21 = i2 + 6;
            st.z0(77, (bArr[i21] >> 0) & 15);
            int i22 = (bArr[i21] >> 0) & 15;
            if (i22 == 3) {
                i12 = 0;
                i13 = 0;
                i14 = 1;
            } else if (i22 == 5) {
                i13 = 0;
                i14 = 1;
                i12 = 1;
            } else if (i22 != 6) {
                switch (i22) {
                    case 12:
                        i12 = 0;
                        i14 = 1;
                        i13 = 1;
                        break;
                    case 13:
                        i14 = 0;
                        i12 = 1;
                        i13 = i12;
                        break;
                    case 14:
                        i14 = 1;
                        i12 = i14;
                        i13 = i12;
                        break;
                    default:
                        i14 = 0;
                        i12 = i14;
                        i13 = i12;
                        break;
                }
            } else {
                i14 = 0;
                i13 = 0;
                i12 = 1;
            }
            st.z0(20, i14);
            st.z0(19, i12);
            st.z0(18, i13);
            st.z0(22, i13);
            st.z0(21, bArr[i2 + 7] & DhcpPacket.DHCP_DOMAIN_NAME);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                b2 = 255;
                b3 = bArr[i2 + 9];
            } else {
                b3 = bArr[i2 + 8];
                b2 = 255;
            }
            int i23 = b3 & b2;
            if (i23 == 254) {
                st.z0(27, -2);
            } else if (i23 == b2) {
                st.z0(27, -3);
            } else {
                st.z0(27, i23 * 5);
            }
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                b4 = 255;
                b5 = bArr[i2 + 8];
            } else {
                b5 = bArr[i2 + 9];
                b4 = 255;
            }
            int i24 = b5 & b4;
            if (i24 == 254) {
                st.z0(28, -2);
            } else if (i24 == b4) {
                st.z0(28, -3);
            } else {
                st.z0(28, i24 * 5);
            }
            int i25 = bArr[i2 + 10] & 255;
            if (i25 == 1) {
                i15 = 0;
                i16 = 1;
            } else if (i25 != 2) {
                i16 = i25 != 3 ? 0 : 1;
                i15 = i16;
            } else {
                i16 = 0;
                i15 = 1;
            }
            st.z0(47, i16);
            st.z0(46, i15);
            st.z0(44, bArr[i2 + 11] & DhcpPacket.DHCP_DOMAIN_NAME);
            int i26 = bArr[i2 + 12] & 255;
            if (i26 == 254) {
                st.z0(40, -2);
            } else if (i26 == 255) {
                st.z0(40, -3);
            } else {
                st.z0(40, i26 * 5);
            }
        }
        byte b6 = bArr[i2];
        if (b6 == 29) {
            int i27 = i2 + 2;
            int i28 = bArr[i27] & 255;
            int i29 = i2 + 3;
            int i30 = bArr[i29] & 255;
            int i31 = i2 + 4;
            int i32 = bArr[i31] & 255;
            int i33 = i2 + 5;
            int i34 = bArr[i33] & 255;
            if (i28 == 0 && i30 == 0 && i32 == 0 && i34 == 0) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i28 || l0.c0.f13058h != i30 || l0.c0.f13059i != i32 || l0.c0.f13060j != i34) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 4;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i28;
            l0.c0.f13058h = i30;
            l0.c0.f13059i = i32;
            l0.c0.f13060j = i34;
            u0.d.D2(a3(bArr[i27] & 255));
            u0.d.E2(a3(bArr[i29] & 255));
            u0.d.F2(a3(bArr[i31] & 255));
            u0.d.G2(a3(bArr[i33] & 255));
        }
        if (b6 == 30) {
            u0.d.R2(a3(bArr[i2 + 2] & 255));
            u0.d.S2(a3(bArr[i2 + 3] & 255));
            u0.d.T2(a3(bArr[i2 + 4] & 255));
            u0.d.U2(a3(255 & bArr[i2 + 5]));
            int i35 = i2 + 6;
            st.z0(125, (bArr[i35] >> 6) & 1);
            st.z0(126, (bArr[i35] >> 7) & 1);
            st.z0(127, (bArr[i35] >> 0) & 7);
            return;
        }
        if (b6 == 32) {
            byte b7 = bArr[i2 + 2];
            byte b8 = bArr[i2 + 3];
            this.f4101i = b7 & 255;
            int i36 = pt.f9191a;
            if (i36 == 8126917 || i36 == 8192453) {
                int i37 = 0;
                while (true) {
                    iArr = this.f4105k;
                    if (i37 < iArr.length) {
                        int i38 = this.f4101i;
                        if (i38 != iArr[i37][0]) {
                            i37++;
                        } else if (i38 != 0) {
                            this.f4099h = i37;
                        }
                    }
                }
                if ((b8 & 255) != 0) {
                    if (i37 < iArr.length) {
                        l0.b0.l0(iArr[i37][1], 0);
                        return;
                    }
                    return;
                }
                int i39 = this.f4099h;
                if (i39 < iArr.length) {
                    i4 = 255;
                    if (i39 != 255) {
                        l0.b0.l0(iArr[i39][1], 1);
                    }
                } else {
                    i4 = 255;
                }
                this.f4099h = i4;
                return;
            }
            int i40 = 0;
            while (true) {
                iArr2 = this.f4103j;
                if (i40 < iArr2.length) {
                    int i41 = this.f4101i;
                    if (i41 != iArr2[i40][0]) {
                        i40++;
                    } else if (i41 != 0) {
                        this.f4099h = i40;
                    }
                }
            }
            int i42 = this.f4101i;
            if (i42 == 3) {
                if (b8 == 1) {
                    if (u0.b.D != 13 || o1.u.S(a.b.Q)) {
                        l0.b0.l0(3, 0);
                        l0.b0.l0(3, 1);
                        return;
                    } else {
                        z.k.s(227, -125, 2, 15, 1);
                        z.k.s(227, -125, 2, 15, 0);
                        return;
                    }
                }
                return;
            }
            if (i42 == 4) {
                if (b8 == 1) {
                    if (u0.b.D != 13 || o1.u.S(a.b.Q)) {
                        l0.b0.l0(4, 0);
                        l0.b0.l0(4, 1);
                        return;
                    } else {
                        z.k.s(227, -125, 2, 16, 1);
                        z.k.s(227, -125, 2, 16, 0);
                        return;
                    }
                }
                return;
            }
            if (i42 != 18) {
                if (i42 == 22) {
                    if ((b8 & 255) == 1) {
                        pt.f9199e.e();
                        return;
                    } else {
                        pt.f9199e.f();
                        return;
                    }
                }
                if ((b8 & 255) != 0) {
                    if (i40 < iArr2.length) {
                        l0.b0.l0(iArr2[i40][1], 0);
                        return;
                    }
                    return;
                }
                int i43 = this.f4099h;
                if (i43 < iArr2.length) {
                    i6 = 255;
                    if (i43 != 255) {
                        l0.b0.l0(iArr2[i43][1], 1);
                    }
                } else {
                    i6 = 255;
                }
                this.f4099h = i6;
                return;
            }
            if (!st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") && !st.o0("/sys/fytver/fyt_bin_version").contains("Lt18") && (i5 = pt.f9191a) != 12648900 && i5 != 16253383) {
                if (b8 == 1) {
                    l0.b0.l0(5, 0);
                    l0.b0.l0(5, 1);
                    return;
                }
                return;
            }
            if (this.f4114t != b8) {
                if (o1.u.S(a.b.Q)) {
                    if (b8 == 2 && this.f4114t == 1) {
                        l0.b0.l0(5, 0);
                        l0.b0.l0(5, 1);
                    }
                } else if (b8 == 2 && this.f4114t == 1) {
                    o1.u.z();
                } else if (b8 == 0 && this.f4114t == 1) {
                    l0.b0.l0(5, 0);
                    l0.b0.l0(5, 1);
                }
                this.f4114t = b8;
                return;
            }
            return;
        }
        if (b6 == 53) {
            st.k(bArr[i2 + 3], bArr[i2 + 2], false, 380);
            return;
        }
        if (b6 == 98) {
            int i44 = i2 + 2;
            if (this.f4115u != bArr[i44]) {
                byte b9 = bArr[i44];
                this.f4115u = b9;
                if (b9 == 3 || o1.u.S(a.b.Q)) {
                    return;
                }
                o1.u.f(a.b.R);
                return;
            }
            return;
        }
        if (b6 == 35) {
            int i45 = i2 + 2;
            int i46 = (bArr[i45] & 255) << 24;
            int i47 = i2 + 3;
            int i48 = i2 + 4;
            int i49 = ((bArr[i47] & 255) << 8) | (bArr[i48] & 255);
            if (i49 == 65535) {
                i49 = 0;
            }
            st.z0(99, i49 | i46);
            o1.x.C(pt.f9201f, 1049, new int[]{16, ((bArr[i45] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i47] << 8) & 65280) | (bArr[i48] & 255)}, null, null);
            for (int i50 = 0; i50 < 5; i50++) {
                int i51 = i2 + (i50 * 2);
                int[] iArr4 = {i50, (bArr[i51 + 6] & 255) | ((bArr[i51 + 5] & 255) << 8) | i46};
                if (st.D0(100, iArr4, this.f4089c[i50])) {
                    this.f4089c[i50] = iArr4;
                }
            }
            return;
        }
        if (b6 == 36) {
            int i52 = 255 & bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (i52 >> 6) & 1);
                st.z0(2, (i52 >> 7) & 1);
            } else {
                st.z0(1, (i52 >> 7) & 1);
                st.z0(2, (i52 >> 6) & 1);
            }
            st.z0(3, (i52 >> 5) & 1);
            st.z0(4, (i52 >> 4) & 1);
            st.z0(5, (i52 >> 3) & 1);
            st.z0(0, (i52 >> 0) & 1);
            st.z0(137, (i52 >> 1) & 1);
            int i53 = i2 + 3;
            st.z0(138, (bArr[i53] >> 1) & 1);
            if (u0.b.f17352r0 != 0 || this.f4091d == (bArr[i53] & 1)) {
                return;
            }
            int i54 = bArr[i53] & 1;
            this.f4091d = i54;
            if (i54 == 1) {
                this.f4093e = 5;
                return;
            } else {
                if (i54 == 0) {
                    this.f4093e = 5;
                    return;
                }
                return;
            }
        }
        if (b6 == 100) {
            byte b10 = bArr[i2 + 2];
            byte b11 = bArr[i2 + 3];
            this.f4107m = b10 & 255;
            int i55 = 0;
            while (true) {
                iArr3 = this.f4108n;
                if (i55 < iArr3.length) {
                    int i56 = this.f4107m;
                    if (i56 != iArr3[i55][0]) {
                        i55++;
                    } else if (i56 != 0) {
                        this.f4106l = i55;
                    }
                }
            }
            if ((b11 & 255) != 0) {
                if (i55 < iArr3.length) {
                    l0.b0.l0(iArr3[i55][1], 0);
                    return;
                }
                return;
            }
            int i57 = this.f4106l;
            if (i57 < iArr3.length) {
                i7 = 255;
                if (i57 != 255) {
                    l0.b0.l0(iArr3[i57][1], 1);
                }
            } else {
                i7 = 255;
            }
            this.f4106l = i7;
            return;
        }
        if (b6 == 101) {
            if (o1.u.a0()) {
                return;
            }
            pt.f9199e.g(((bArr[i2 + 2] & 255) * a.f.w()) / 255, ((bArr[i2 + 3] & 255) * a.f.i()) / 255);
            return;
        }
        switch (b6) {
            case 38:
                byte b12 = bArr[i2 + 2];
                int[] iArr5 = new int[1];
                iArr5[0] = (b12 & 128) == 0 ? 0 : 1;
                st.z0(101, iArr5);
                st.z0(102, (b12 & 112) >> 4);
                st.z0(103, (b12 & DhcpPacket.DHCP_HOST_NAME) >> 2);
                st.z0(104, b12 & 3);
                byte b13 = bArr[i2 + 3];
                int[] iArr6 = new int[1];
                iArr6[0] = (b13 & 128) == 0 ? 0 : 1;
                st.z0(105, iArr6);
                int[] iArr7 = new int[1];
                iArr7[0] = (b13 & 64) == 0 ? 0 : 1;
                st.z0(106, iArr7);
                int[] iArr8 = new int[1];
                iArr8[0] = (b13 & 32) == 0 ? 0 : 1;
                st.z0(107, iArr8);
                int[] iArr9 = new int[1];
                iArr9[0] = (b13 & 16) == 0 ? 0 : 1;
                st.z0(108, iArr9);
                st.z0(109, b13 & 7);
                byte b14 = bArr[i2 + 4];
                int[] iArr10 = new int[1];
                iArr10[0] = (b14 & 128) == 0 ? 0 : 1;
                st.z0(110, iArr10);
                int[] iArr11 = new int[1];
                iArr11[0] = (b14 & 64) == 0 ? 0 : 1;
                st.z0(111, iArr11);
                int[] iArr12 = new int[1];
                iArr12[0] = (b14 & 32) == 0 ? 0 : 1;
                st.z0(112, iArr12);
                int[] iArr13 = new int[1];
                iArr13[0] = (b14 & 16) == 0 ? 0 : 1;
                st.z0(113, iArr13);
                int[] iArr14 = new int[1];
                iArr14[0] = (b14 & 8) == 0 ? 0 : 1;
                st.z0(114, iArr14);
                st.z0(115, b14 & 7);
                byte b15 = bArr[i2 + 5];
                int[] iArr15 = new int[1];
                iArr15[0] = (b15 & 128) == 0 ? 0 : 1;
                st.z0(116, iArr15);
                int[] iArr16 = new int[1];
                iArr16[0] = (b15 & 64) == 0 ? 0 : 1;
                st.z0(117, iArr16);
                st.z0(118, (b15 >> 2) & 3);
                st.z0(120, b15 & 3);
                byte b16 = bArr[i2 + 6];
                st.z0(121, (b16 >> 2) & 7);
                st.z0(122, b16 & 3);
                st.z0(159, (b16 >> 5) & 3);
                break;
            case 39:
                int i58 = (bArr[i2 + 2] & 255) << 24;
                for (int i59 = 0; i59 < 15; i59++) {
                    int i60 = i2 + (i59 * 2);
                    int[] iArr17 = {i59, (bArr[i60 + 4] & 255) | ((bArr[i60 + 3] & 255) << 8) | i58};
                    if (st.D0(119, iArr17, this.f4087b[i59])) {
                        this.f4087b[i59] = iArr17;
                    }
                }
                break;
            case 40:
                int i61 = pt.f9191a;
                if (i61 != 6619590 && i61 != 4063687 && i61 != 4129223 && i61 != 4719047) {
                    int i62 = bArr[i2 + 2] & 255;
                    st.z0(10, (i62 >> 7) & 1);
                    st.z0(11, (i62 >> 6) & 1);
                    st.z0(12, (i62 >> 5) & 1);
                    st.z0(58, (i62 >> 4) & 1);
                    st.z0(13, (i62 >> 3) & 1);
                    st.z0(14, (i62 >> 2) & 1);
                    st.z0(15, (i62 >> 1) & 1);
                    st.z0(17, (i62 >> 0) & 1);
                    int i63 = bArr[i2 + 3] & 255;
                    st.z0(18, (i63 >> 7) & 1);
                    st.z0(19, (i63 >> 6) & 1);
                    int i64 = i63 >> 5;
                    st.z0(20, i64 & 1);
                    st.z0(77, i64 & 7);
                    int i65 = i63 & 15;
                    st.z0(21, i65 > 7 ? 7 : i65);
                    int i66 = i2 + 4;
                    int i67 = bArr[i66] & 255;
                    int i68 = i2 + 5;
                    int i69 = bArr[i68] & 255;
                    if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                        i67 = bArr[i68] & 255;
                        i69 = bArr[i66] & 255;
                    }
                    if (i67 == 0) {
                        st.z0(27, -2);
                    } else if (i67 == 31) {
                        st.z0(27, -3);
                    } else if (i67 >= 1 && i67 <= 29) {
                        st.z0(27, (i67 * 5) + 175);
                    } else if (i67 < 33 || i67 > 38) {
                        st.z0(27, -1);
                    } else {
                        st.z0(27, ((i67 - 33) * 5) + 150);
                    }
                    if (i69 == 0) {
                        st.z0(28, -2);
                    } else if (i69 == 31) {
                        st.z0(28, -3);
                    } else if (i69 >= 1 && i69 <= 29) {
                        st.z0(28, (i69 * 5) + 175);
                    } else if (i69 < 33 || i67 > 38) {
                        st.z0(28, -1);
                    } else {
                        st.z0(28, ((i69 - 33) * 5) + 150);
                    }
                    int i70 = bArr[i2 + 6] & 255;
                    st.z0(33, (i70 >> 7) & 1);
                    st.z0(16, (i70 >> 6) & 1);
                    st.z0(54, (i70 >> 5) & 1);
                    st.z0(76, (i70 >> 4) & 1);
                    st.z0(35, (i70 >> 3) & 1);
                    switch (pt.f9191a) {
                        case 1114567:
                        case 1180103:
                        case 3604935:
                        case 4194759:
                        case 4784583:
                        case 6554056:
                        case 6619592:
                        case 10092999:
                        case 10158535:
                        case 12059080:
                        case 12124616:
                        case 12976584:
                        case 13042120:
                        case 15204806:
                        case 16187846:
                            int i71 = (i70 >> 2) & 1;
                            if (this.f4119y != i71) {
                                this.f4119y = i71;
                                if (i71 == 0 && st.j0().equals("com.syu.carinfo.air.Air_Activity_All_NewAdd_HP")) {
                                    l0.b0.l0(6, 0);
                                    l0.b0.l0(6, 1);
                                }
                            }
                            break;
                    }
                    st.z0(67, (i70 >> 2) & 1);
                    st.z0(37, i70 & 1);
                    int i72 = bArr[i2 + 7] & 255;
                    if (i72 == 0) {
                        st.z0(40, -2);
                    } else if (i72 == 31) {
                        st.z0(40, -3);
                    } else if (i72 >= 1 && i72 <= 29) {
                        st.z0(40, (i72 + 35) * 5);
                    } else if (i72 < 33 || i72 > 38) {
                        st.z0(40, -1);
                    } else {
                        st.z0(40, ((i72 - 33) * 5) + 150);
                    }
                    int i73 = bArr[i2 + 8] & 255;
                    st.z0(42, (i73 >> 7) & 1);
                    st.z0(46, (i73 >> 6) & 1);
                    st.z0(47, (i73 >> 5) & 1);
                    st.z0(43, (i73 >> 4) & 1);
                    st.z0(44, i73 & 15);
                    int i74 = i2 + 10;
                    st.z0(85, (bArr[i74] >> 4) & 1);
                    st.z0(92, (bArr[i74] >> 2) & 1);
                    st.z0(34, (bArr[i74] >> 3) & 1);
                    st.z0(75, (bArr[i74] >> 1) & 1);
                    int i75 = bArr[i2 + 9] & 255;
                    if (i75 == 0) {
                        st.z0(41, -2);
                    } else if (i75 == 31) {
                        st.z0(41, -3);
                    } else if (i75 >= 1 && i75 <= 29) {
                        st.z0(41, (i75 + 35) * 5);
                    } else if (i75 < 33 || i75 > 38) {
                        st.z0(41, -1);
                    } else {
                        st.z0(41, ((i75 - 33) * 5) + 150);
                    }
                    int i76 = pt.f9191a;
                    if (i76 == 3473863 || i76 == 3539399) {
                        int i77 = i2 + 11;
                        st.z0(29, (bArr[i77] >> 4) & 15);
                        st.z0(30, (bArr[i77] >> 0) & 15);
                    }
                    break;
                }
                break;
            case 41:
                st.k(bArr[i2 + 2], bArr[i2 + 3], false, 380);
                break;
            case 42:
                int i78 = i2 + 2;
                int i79 = ((((bArr[i78] >> 2) & 1) << 3) & 8) | ((((bArr[i78] >> 3) & 1) << 4) & 16) | ((u0.b.f17361w << 6) & 64);
                o1.x[] xVarArr = pt.f9201f;
                o1.x.C(xVarArr, 1049, new int[]{11, i79}, null, null);
                l0.c0.N1((bArr[i78] >> 2) & 1, (bArr[i78] >> 3) & 1, 0);
                st.z0(1032, ((bArr[i2 + 3] & 255) << 8) | ((bArr[i2 + 4] & 255) << 0));
                st.z0(123, (((bArr[i2 + 7] & 255) << 16) & Spanned.SPAN_PRIORITY) | (((bArr[i2 + 8] & 255) << 8) & 65280) | ((bArr[i2 + 9] & 255) << 0));
                int i80 = (((bArr[i2 + 10] & 255) << 8) & 65280) | ((bArr[i2 + 11] & 255) << 0);
                st.z0(124, i80);
                st.z0(98, i80);
                o1.x.C(xVarArr, 1049, new int[]{5, i80}, null, null);
                int i81 = bArr[i2 + 12] & 255;
                if (i81 == 0) {
                    u0.d.A3(0);
                } else if ((i81 & 128) == 128) {
                    u0.d.A3(1000 - ((256 - i81) * 10));
                } else {
                    u0.d.A3((i81 * 10) + 1000);
                }
                break;
            case 43:
                int i82 = i2 + 2;
                int i83 = (bArr[i82] & 255) << 24;
                int i84 = ((bArr[i2 + 3] & 255) << 8) | (bArr[i2 + 4] & 255);
                if (i84 == 65535) {
                    i84 = 0;
                }
                st.z0(149, i84 | i83);
                st.z0(150, bArr[i82] & 255);
                st.z0(152, i83 | ((bArr[i2 + 5] & 255) << 8) | (bArr[i2 + 6] & 255));
                st.z0(151, (bArr[i2 + 8] & 255) | ((bArr[i2 + 7] & 255) << 8));
                break;
            default:
                switch (b6) {
                    case 48:
                        st.M(new String(bArr, i2 + 2, i3 - 2));
                        break;
                    case 49:
                        int i85 = i2 + 2;
                        st.z0(128, (bArr[i85] >> 4) & 15);
                        int i86 = (bArr[i85] >> 0) & 15;
                        if (B0 == 1) {
                            i86 = 14 - i86;
                        }
                        st.z0(129, i86);
                        int i87 = i2 + 3;
                        st.z0(130, (bArr[i87] >> 4) & 15);
                        st.z0(131, (bArr[i87] >> 0) & 15);
                        int i88 = i2 + 4;
                        st.z0(132, (bArr[i88] >> 4) & 15);
                        st.z0(133, (bArr[i88] >> 0) & 15);
                        st.z0(134, (bArr[i2 + 5] >> 0) & 255);
                        int i89 = i2 + 6;
                        st.z0(135, (bArr[i89] >> 0) & 1);
                        st.z0(146, (bArr[i89] >> 4) & 3);
                        break;
                    case 50:
                        byte b17 = bArr[i2 + 2];
                        int i90 = b17 & 1;
                        int i91 = i90 >> 6;
                        if (i90 != 0) {
                            if (i91 == 0) {
                                B3(1);
                            }
                            this.f4116v = true;
                        } else {
                            this.f4116v = false;
                        }
                        int i92 = (b17 & 8) == 0 ? 0 : 1;
                        f4070k0 = i92;
                        st.z0(Process.MEDIA_UID, i92);
                        if (u0.b.f17352r0 != 0) {
                            if (!st.l0()) {
                                if (pt.f9191a != 10879431) {
                                    if (f4070k0 != 0) {
                                        st.a(1);
                                    } else {
                                        st.a(0);
                                    }
                                    break;
                                } else {
                                    int i93 = this.f4091d;
                                    int i94 = f4070k0;
                                    if (i93 != i94) {
                                        this.f4091d = i94;
                                        if (i94 == 1) {
                                            if (!o1.u.T(a.b.O)) {
                                                st.t();
                                            }
                                            break;
                                        } else if (i94 == 0 && o1.u.T(a.b.O)) {
                                            st.f();
                                            break;
                                        }
                                    }
                                }
                            }
                        } else {
                            int i95 = this.f4091d;
                            int i96 = f4070k0;
                            if (i95 != i96) {
                                this.f4091d = i96;
                                if (!st.l0()) {
                                    int i97 = this.f4091d;
                                    if (i97 == 1) {
                                        if (!o1.u.a0()) {
                                            st.z0(164, 1);
                                            SystemProperties.set("persist.lesc.video.ignore", "true");
                                            a.i.a0(200L);
                                            this.f4095f = true;
                                            o1.u.z();
                                        }
                                        break;
                                    } else if (i97 == 0 && this.f4095f && o1.u.a0()) {
                                        st.z0(164, 0);
                                        a.i.a0(350L);
                                        SystemProperties.set("persist.lesc.video.ignore", "false");
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        switch (b6) {
                            case 85:
                                if (pt.f9191a == 6619590) {
                                    int i98 = i2 + 5;
                                    st.z0(37, (bArr[i98] >> 7) & 1);
                                    int i99 = (bArr[i98] >> 7) & 1;
                                    int i100 = i2 + 2;
                                    int i101 = bArr[i100] & 255;
                                    int i102 = i2 + 3;
                                    int i103 = bArr[i102] & 255;
                                    if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                                        i101 = bArr[i102] & 255;
                                        i103 = bArr[i100] & 255;
                                    }
                                    if (i101 == 16) {
                                        st.z0(27, -2);
                                    } else if (i101 == 80) {
                                        st.z0(27, -3);
                                    } else if (i99 == 1) {
                                        if (i101 < 34 || i101 > 54) {
                                            st.z0(27, -1);
                                        } else {
                                            st.z0(27, (i101 * 10) + 310);
                                        }
                                    } else if (i101 < 32 || i101 > 64) {
                                        st.z0(27, -1);
                                    } else {
                                        st.z0(27, i101 * 5);
                                    }
                                    if (i103 == 16) {
                                        st.z0(28, -2);
                                    } else if (i103 == 80) {
                                        st.z0(28, -3);
                                    } else if (i99 == 1) {
                                        if (i103 < 34 || i103 > 54) {
                                            st.z0(28, -1);
                                        } else {
                                            st.z0(28, (i103 * 10) + 310);
                                        }
                                    } else if (i103 < 32 || i103 > 64) {
                                        st.z0(28, -1);
                                    } else {
                                        st.z0(28, i103 * 5);
                                    }
                                    int i104 = i2 + 4;
                                    st.z0(21, bArr[i104] & DhcpPacket.DHCP_DOMAIN_NAME);
                                    switch ((bArr[i104] >> 4) & 15) {
                                        case 1:
                                            i8 = 0;
                                            i9 = 0;
                                            i10 = 1;
                                            break;
                                        case 2:
                                            i8 = 0;
                                            i10 = 1;
                                            i9 = i10;
                                            break;
                                        case 3:
                                            i8 = 0;
                                            i10 = 0;
                                            i9 = 1;
                                            break;
                                        case 4:
                                            i10 = 0;
                                            i8 = 1;
                                            i9 = 1;
                                            break;
                                        case 5:
                                            i9 = 0;
                                            i8 = 1;
                                            i10 = 1;
                                            break;
                                        case 6:
                                            i10 = 0;
                                            i9 = 0;
                                            i8 = 1;
                                            break;
                                        case 7:
                                            i8 = 1;
                                            i10 = i8;
                                            i9 = i10;
                                            break;
                                        default:
                                            i8 = 0;
                                            i10 = i8;
                                            i9 = i10;
                                            break;
                                    }
                                    st.z0(18, i8);
                                    st.z0(19, i10);
                                    st.z0(20, i9);
                                    st.z0(67, (bArr[i98] >> 2) & 1);
                                    st.z0(17, (bArr[i98] >> 3) & 1);
                                    int i105 = i2 + 6;
                                    st.z0(13, (bArr[i105] >> 0) & 1);
                                    st.z0(11, (bArr[i105] >> 1) & 1);
                                    st.z0(62, (bArr[i105] >> 2) & 1);
                                    st.z0(12, (bArr[i105] >> 3) & 1);
                                    st.z0(16, (bArr[i105] >> 6) & 1);
                                    st.z0(15, (bArr[i105] >> 7) & 1);
                                    int i106 = bArr[i2 + 7] & 255;
                                    if (i106 == 0 || i106 == 255) {
                                        u0.d.A3(0);
                                    } else {
                                        u0.d.A3((i106 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                                    }
                                    break;
                                }
                                break;
                            case 86:
                                if (pt.f9191a == 6619590) {
                                    int i107 = i2 + 6;
                                    st.z0(71, (bArr[i107] >> 1) & 1);
                                    st.z0(66, (bArr[i107] >> 2) & 1);
                                    st.z0(52, (bArr[i107] >> 3) & 1);
                                    break;
                                }
                                break;
                            case 87:
                                if (pt.f9191a == 6619590) {
                                    int i108 = i2 + 2;
                                    st.z0(29, (bArr[i108] >> 4) & 3);
                                    st.z0(30, (bArr[i108] >> 0) & 3);
                                    st.z0(31, (bArr[i108] >> 6) & 3);
                                    st.z0(32, (bArr[i108] >> 2) & 3);
                                    int i109 = i2 + 5;
                                    st.z0(49, (bArr[i109] >> 0) & 1);
                                    st.z0(50, (bArr[i109] >> 1) & 1);
                                    break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.K.j();
        l0.b0.o0(this.f4102i0);
        st.r0(this.f4098g0);
        u0.c.f17369a.d(this.f4096f0);
        l0.b0.p0(this.J);
        u0.c.f17381m.d(this.I);
        y0.g.f18105t.d(this.A);
        h0.d.f2523a.d(this.G);
        u0.c.G.d(this.D);
        u0.c.f17394z.d(this.f4118x);
        Intent intent = new Intent("android.fyt.screenbutton.CanbusHide");
        intent.setPackage("com.fyt.screenbutton");
        App.c().startService(intent);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 166) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 27) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            E3(38, iArr[0]);
        }
        if (i2 == 57) {
            I3(iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
            return;
        }
        if (i2 == 1005) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] == 0) {
                E3(33, 1);
            } else if (iArr[0] == 1) {
                E3(33, 2);
            } else if (iArr[0] == 3) {
                E3(33, 3);
            } else if (iArr[0] == 2) {
                E3(33, 6);
            }
            if (f4070k0 == 0 || iArr[0] != 4) {
                return;
            }
            E3(32, 0);
            return;
        }
        if (i2 == 1029) {
            if (T2(iArr, 2)) {
                int iW = (iArr[1] * 255) / a.f.w();
                int i3 = (iArr[2] * 255) / a.f.i();
                if (App.c().getResources().getConfiguration().orientation == 1) {
                    i3 = (iArr[2] * 255) / BluetoothClass.Device.PHONE_CORDLESS;
                }
                if (iArr[0] == 0) {
                    z.k.s(227, 134, 2, iW, i3);
                    return;
                } else {
                    z.k.s(227, 134, 2, 0, 0);
                    return;
                }
            }
            return;
        }
        if (i2 == 29) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            E3(37, iArr[0]);
            return;
        }
        if (i2 == 30) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            st.z0(158, iArr[0]);
            return;
        }
        switch (i2) {
            case 0:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] < 0) {
                        iArr[0] = 0;
                    } else if (iArr[0] > 4) {
                        iArr[0] = 4;
                    }
                    E3(6, iArr[0]);
                    break;
                }
                break;
            case 1:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    E3(0, iArr[0]);
                    break;
                }
                break;
            case 2:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    E3(1, iArr[0]);
                    break;
                }
                break;
            case 3:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    E3(2, iArr[0]);
                    break;
                }
                break;
            case 4:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    E3(3, iArr[0]);
                    break;
                }
                break;
            case 5:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    E3(4, iArr[0]);
                    break;
                }
                break;
            case 6:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] < 0) {
                        iArr[0] = 0;
                    } else if (iArr[0] > 6) {
                        iArr[0] = 6;
                    }
                    E3(5, iArr[0]);
                    break;
                }
                break;
            case 7:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] < 0) {
                        iArr[0] = 0;
                    } else if (iArr[0] > 3) {
                        iArr[0] = 3;
                    }
                    E3(7, iArr[0]);
                    break;
                }
                break;
            case 8:
                E3(8, 0);
                break;
            case 9:
                E3(9, 0);
                break;
            case 10:
                E3(10, 0);
                break;
            case 11:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] < 0) {
                        iArr[0] = 0;
                    } else if (iArr[0] > 3) {
                        iArr[0] = 3;
                    }
                    E3(12, iArr[0]);
                    break;
                }
                break;
            case 12:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    E3(13, iArr[0]);
                    break;
                }
                break;
            case 13:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    E3(14, iArr[0]);
                    break;
                }
                break;
            case 14:
                if (iArr != null && iArr.length > 0) {
                    int i4 = iArr[0];
                    if (i4 == 0) {
                        E3(15, 0);
                        break;
                    } else if (i4 == 1) {
                        E3(15, 1);
                        break;
                    }
                }
                break;
            case 15:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    E3(16, iArr[0]);
                    break;
                }
                break;
            case 16:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    E3(17, iArr[0]);
                    break;
                }
                break;
            case 17:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    E3(18, iArr[0]);
                    break;
                }
                break;
            case 18:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    E3(19, iArr[0]);
                    break;
                }
                break;
            case 19:
                if (iArr != null && iArr.length > 0) {
                    E3(35, iArr[0]);
                    break;
                }
                break;
            case 20:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] == 65) {
                        z.k.s(227, -112, 2, 65, 1);
                        z.k.s(227, -112, 2, 65, 2);
                        z.k.s(227, -112, 2, 65, 3);
                    } else if (iArr[0] == 31) {
                        z.k.s(227, -112, 2, 31, 0);
                    }
                    break;
                }
                break;
            case 21:
                if (iArr != null && iArr.length > 0) {
                    E3(34, iArr[0]);
                    break;
                }
                break;
            case 22:
                if (iArr != null && iArr.length > 1) {
                    if (!SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                        if (iArr[0] == 42 && iArr[1] == 1) {
                            if (pt.f9203g[67] == 1) {
                                st.z0(67, 0);
                            } else {
                                st.z0(67, 1);
                            }
                        }
                        C3(iArr[0], iArr[1]);
                    } else if (iArr[0] == 2) {
                        C3(4, iArr[1]);
                    } else if (iArr[0] == 3) {
                        C3(5, iArr[1]);
                    } else if (iArr[0] == 4) {
                        C3(2, iArr[1]);
                    } else if (iArr[0] != 5) {
                        C3(iArr[0], iArr[1]);
                    } else {
                        C3(3, iArr[1]);
                    }
                    break;
                }
                break;
            case 23:
                if (iArr != null && iArr.length > 0) {
                    E3(20, iArr[0]);
                    break;
                }
                break;
            case 24:
                if (iArr != null && iArr.length > 0) {
                    z.k.s(227, 51, 1, (byte) iArr[0]);
                    break;
                }
                break;
            case 25:
                if (iArr != null && iArr.length > 1) {
                    z.k.s(227, 132, 2, iArr[0], iArr[1]);
                    break;
                }
                break;
            default:
                switch (i2) {
                    case 33:
                        U3(new byte[]{90, -91, 2, DhcpPacket.DHCP_CLIENT_IDENTIFIER, (byte) iArr[0], (byte) iArr[1], 0});
                        break;
                    case 34:
                        int i5 = pt.f9191a;
                        if (i5 == 5243335 || i5 == 5308871 || i5 == 5505479) {
                            if (iArr[0] != 1) {
                                if (iArr[0] == 0) {
                                    l0.b0.l0(62, 0);
                                    l0.b0.l0(62, 1);
                                }
                            } else if (!st.j0().equals("com.syu.carinfo.air.Air_Activity_LZ_Haites_Toyota_UI")) {
                                D3();
                            }
                        } else if (iArr[0] != 1) {
                            if (iArr[0] == 0) {
                                l0.b0.l0(62, 0);
                                l0.b0.l0(62, 1);
                            }
                        } else if (!st.j0().equals("com.syu.carinfo.air.Air_Activity_WC_YL_Toyota_UI")) {
                            D3();
                        }
                        break;
                    case 35:
                        st.z0(158, iArr[0]);
                        break;
                    default:
                        switch (i2) {
                            case 40:
                                if (T2(iArr, 2)) {
                                    if (iArr[0] != 39) {
                                        z.k.s(227, -125, 2, iArr[0], iArr[1]);
                                    } else {
                                        J3(iArr[1]);
                                    }
                                }
                                break;
                            case 41:
                                if (T2(iArr, 1)) {
                                    if (pt.U == 1) {
                                        if (iArr[0] == 1) {
                                            o1.x.x(pt.f9201f, 1001, 0);
                                        } else {
                                            o1.x.x(pt.f9201f, 1001, 1);
                                        }
                                    }
                                    z.k.s(227, -29, 1, iArr[0]);
                                }
                                break;
                            case 42:
                                if (T2(iArr, 2)) {
                                    z.k.s(227, -122, 2, iArr[0], iArr[1]);
                                }
                                break;
                            case 43:
                                if (T2(iArr, 2)) {
                                    z.k.s(227, 144, 2, iArr[0], iArr[1]);
                                }
                                break;
                            case 44:
                                if (T2(iArr, 2)) {
                                    int i6 = iArr[0];
                                    if (i6 != 7) {
                                        switch (i6) {
                                            case 97:
                                                M3(iArr[1]);
                                                break;
                                            case 98:
                                                L3(iArr[1]);
                                                break;
                                            case 99:
                                                N3(iArr[1]);
                                                break;
                                            default:
                                                z.k.s(227, 132, 2, iArr[0], iArr[1]);
                                                break;
                                        }
                                    } else {
                                        T3(iArr[1]);
                                        z.k.s(227, 132, 2, iArr[0], iArr[1]);
                                        break;
                                    }
                                }
                                break;
                            case 45:
                                P3(iArr[0]);
                                O3(iArr[1]);
                                break;
                            case 46:
                                if (iArr[0] == 1) {
                                    y0.h.u0(f4074o0);
                                }
                                if (pt.U == 1) {
                                    if (iArr[0] == 1) {
                                        o1.x.x(pt.f9201f, 1001, 0);
                                    } else {
                                        o1.x.x(pt.f9201f, 1001, 1);
                                    }
                                }
                                z.k.s(227, 227, 1, iArr[0]);
                                break;
                            case 47:
                                R3(iArr[0]);
                                break;
                            case 48:
                                H3(iArr[0]);
                                break;
                            case 49:
                                F3(iArr[0]);
                                break;
                            case 50:
                                G3(iArr[0]);
                                break;
                            case 51:
                                Q3(iArr[0]);
                                break;
                            case 52:
                                b3(iArr[0]);
                                break;
                            case 53:
                                K3(iArr[0]);
                                break;
                            case 54:
                                S3(iArr[0]);
                                break;
                        }
                        break;
                }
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

    @Override // o1.q
    public void b(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (bArr != null) {
            a.f.p().t(LogType.CANBUS, "OBD Rcv--> " + o1.b0.d(bArr, 0, bArr.length));
            int i9 = pt.f9191a;
            if (i9 == 4063687 || i9 == 4129223 || i9 == 4719047) {
                int[] iArr = new int[bArr.length];
                int length = bArr.length - 1;
                for (int i10 = 0; i10 < length; i10++) {
                    iArr[i10] = bArr[i10] & 255;
                }
                o1.x.B(pt.f9201f, 1052, iArr);
            }
        }
        int i11 = pt.f9191a;
        if (i11 == 4129223 || i11 == 4063687 || i11 == 4719047) {
            if (bArr == null || bArr.length <= 0) {
                return;
            }
            if (this.f4110p + bArr.length > 1024) {
                this.f4110p = 0;
                this.f4111q = 0;
                this.f4112r = 0;
            }
            System.arraycopy(bArr, 0, this.f4109o, this.f4110p, bArr.length);
            int length2 = this.f4110p + bArr.length;
            this.f4110p = length2;
            int i12 = this.f4112r;
            if (i12 != 0) {
                if (i12 >= length2) {
                    return;
                }
                byte b2 = this.f4109o[2];
                int i13 = 3;
                while (true) {
                    i4 = this.f4112r;
                    if (i13 >= i4) {
                        break;
                    }
                    b2 = (byte) (b2 + this.f4109o[i13]);
                    i13++;
                }
                byte b3 = (byte) ((b2 - 1) & 255);
                byte[] bArr2 = this.f4109o;
                if (b3 == bArr2[i4]) {
                    U2(bArr2, 2, bArr2[2]);
                    this.f4111q = this.f4112r + 1;
                } else {
                    this.f4111q = 2;
                }
                this.f4112r = 0;
            }
            int i14 = this.f4110p - 3;
            while (true) {
                i2 = this.f4111q;
                if (i2 >= i14) {
                    break;
                }
                byte[] bArr3 = this.f4109o;
                if (bArr3[i2] == 90 && bArr3[i2 + 1] == -91) {
                    if (this.f4112r > 512) {
                        this.f4112r = 0;
                    } else {
                        int i15 = bArr3[i2 + 2] + i2 + 4;
                        this.f4112r = i15;
                        if (i15 >= this.f4110p) {
                            this.f4112r = i15 - i2;
                            break;
                        }
                        byte b4 = bArr3[i2 + 2];
                        int i16 = i2 + 3;
                        while (true) {
                            i3 = this.f4112r;
                            if (i16 >= i3) {
                                break;
                            }
                            b4 = (byte) (b4 + this.f4109o[i16]);
                            i16++;
                        }
                        byte b5 = (byte) ((b4 - 1) & 255);
                        byte[] bArr4 = this.f4109o;
                        if (b5 == bArr4[i3]) {
                            int i17 = this.f4111q;
                            U2(bArr4, i17 + 2, bArr4[i17 + 2]);
                            this.f4111q = this.f4112r;
                        } else {
                            this.f4111q++;
                        }
                        this.f4112r = 0;
                    }
                }
                this.f4111q++;
            }
            if (i2 != 0) {
                int i18 = this.f4110p - i2;
                this.f4110p = i18;
                if (i18 != 0) {
                    byte[] bArr5 = this.f4109o;
                    System.arraycopy(bArr5, i2, bArr5, 0, i18);
                }
                this.f4111q = 0;
                return;
            }
            return;
        }
        if (i11 != 5112263 && i11 != 5177799 && i11 != 5243335 && i11 != 5308871 && i11 != 5505479) {
            if (bArr == null || bArr.length <= 0) {
                a.i.a0(100L);
                return;
            }
            if (this.f4110p + bArr.length > 1024) {
                this.f4110p = 0;
                this.f4111q = 0;
                this.f4112r = 0;
            }
            System.arraycopy(bArr, 0, this.f4109o, this.f4110p, bArr.length);
            int length3 = this.f4110p + bArr.length;
            this.f4110p = length3;
            int i19 = this.f4112r;
            if (i19 != 0) {
                if (i19 >= length3) {
                    return;
                }
                byte b6 = this.f4109o[1];
                int i20 = 2;
                while (true) {
                    i8 = this.f4112r;
                    if (i20 >= i8) {
                        break;
                    }
                    b6 = (byte) (b6 + this.f4109o[i20]);
                    i20++;
                }
                byte b7 = (byte) (b6 ^ 255);
                byte[] bArr6 = this.f4109o;
                if (b7 == bArr6[i8]) {
                    U2(bArr6, 1, i8 - 1);
                    z.a.f18154i.i(new byte[]{-1});
                    this.f4111q = this.f4112r + 1;
                } else {
                    this.f4111q = 1;
                }
                this.f4112r = 0;
            }
            int i21 = this.f4110p - 2;
            while (true) {
                i6 = this.f4111q;
                if (i6 >= i21) {
                    break;
                }
                byte[] bArr7 = this.f4109o;
                if (bArr7[i6] == 46) {
                    int i22 = bArr7[i6 + 2] & 255;
                    this.f4112r = i22;
                    int i23 = i22 + i6 + 3;
                    this.f4112r = i23;
                    if (i23 >= this.f4110p) {
                        this.f4112r = i23 - i6;
                        break;
                    }
                    byte b8 = bArr7[i6 + 1];
                    int i24 = i6 + 2;
                    while (true) {
                        i7 = this.f4112r;
                        if (i24 >= i7) {
                            break;
                        }
                        b8 = (byte) (b8 + this.f4109o[i24]);
                        i24++;
                    }
                    byte b9 = (byte) (b8 ^ 255);
                    byte[] bArr8 = this.f4109o;
                    if (b9 == bArr8[i7]) {
                        int i25 = this.f4111q;
                        U2(bArr8, i25 + 1, (i7 - i25) - 1);
                        z.a.f18154i.i(new byte[]{-1});
                        this.f4111q = this.f4112r;
                    } else {
                        this.f4111q++;
                    }
                    this.f4112r = 0;
                }
                this.f4111q++;
            }
            if (i6 != 0) {
                int i26 = this.f4110p - i6;
                this.f4110p = i26;
                if (i26 != 0) {
                    byte[] bArr9 = this.f4109o;
                    System.arraycopy(bArr9, i6, bArr9, 0, i26);
                }
                this.f4111q = 0;
                return;
            }
            return;
        }
        if (bArr == null || bArr.length <= 0) {
            a.i.a0(100L);
            return;
        }
        if (this.f4110p + bArr.length > 1024) {
            this.f4110p = 0;
            this.f4111q = 0;
            this.f4112r = 0;
        }
        System.arraycopy(bArr, 0, this.f4109o, this.f4110p, bArr.length);
        int length4 = this.f4110p + bArr.length;
        this.f4110p = length4;
        int i27 = this.f4112r;
        if (i27 != 0) {
            if (i27 >= length4) {
                return;
            }
            byte b10 = this.f4109o[0];
            int i28 = 0;
            while (true) {
                i5 = this.f4112r;
                if (i28 >= i5) {
                    break;
                }
                b10 = (byte) (b10 + this.f4109o[i28]);
                i28++;
            }
            byte b11 = (byte) (b10 & 255);
            byte[] bArr10 = this.f4109o;
            if (b11 == bArr10[i5]) {
                this.f4113s = bArr10[3];
                this.f4111q = i5 + 1;
            } else {
                this.f4111q = 1;
            }
            this.f4112r = 0;
        }
        int i29 = this.f4110p - 1;
        while (true) {
            int i30 = this.f4111q;
            if (i30 >= i29) {
                break;
            }
            if (this.f4109o[i30] == 106) {
                this.f4112r = i30 + 4;
                a.f.p().t(LogType.CANBUS, "mFrameStartIndex--> " + this.f4111q + "mChecksumIndex--> " + this.f4112r);
                int i31 = this.f4112r;
                if (i31 >= this.f4110p) {
                    this.f4112r = i31 - this.f4111q;
                    break;
                }
                byte[] bArr11 = this.f4109o;
                int i32 = this.f4111q;
                byte b12 = bArr11[i32];
                for (int i33 = i32 + 1; i33 < this.f4112r; i33++) {
                    b12 = (byte) (b12 + this.f4109o[i33]);
                }
                byte b13 = (byte) (b12 & 255);
                a.f.p().t(LogType.CANBUS, "checksum2--> " + ((int) b13) + "DATA_MISC[mChecksumIndex]--> " + ((int) this.f4109o[this.f4112r]));
                byte[] bArr12 = this.f4109o;
                int i34 = this.f4112r;
                if (b13 == bArr12[i34]) {
                    this.f4113s = bArr12[this.f4111q + 3];
                    this.f4111q = i34;
                } else {
                    this.f4111q++;
                }
                this.f4112r = 0;
            }
            this.f4111q++;
        }
        int i35 = this.f4111q;
        if (i35 != 0) {
            int i36 = this.f4110p - i35;
            this.f4110p = i36;
            if (i36 != 0) {
                byte[] bArr13 = this.f4109o;
                System.arraycopy(bArr13, i35, bArr13, 0, i36);
            }
            this.f4111q = 0;
        }
    }

    public final void b3(int i2) {
        int i3 = (this.f4104j0 + 1) % 2;
        this.f4104j0 = i3;
        byte[] bArr = new byte[8];
        bArr[0] = 46;
        bArr[1] = DhcpPacket.DHCP_LEASE_TIME;
        bArr[2] = 4;
        bArr[3] = (byte) i2;
        bArr[4] = (byte) (i3 == 0 ? 34 : 204);
        bArr[5] = 0;
        bArr[6] = 0;
        bArr[7] = 0;
        U3(bArr);
    }

    public final void c3(boolean z2) {
        if (u0.b.f17301a0 == 0) {
            return;
        }
        n1.b bVarP = a.f.p();
        LogType logType = LogType.CANBUS;
        bVarP.t(logType, "SoundChangeTo 1111111=== " + this.E);
        if (this.E == z2) {
            return;
        }
        this.E = z2;
        a.f.p().t(logType, "SoundChangeTo 222222=== " + this.E);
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
}
