package k0;

import android.media.videoeditor.MediaProperties;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import android.util.Log;
import com.syu.jni.ToolsJni;
import java.nio.charset.Charset;
import java.util.Locale;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class hl extends nt {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6102d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6108g;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static e.e.a f6090t0 = new e.e.a(0, 0, 0);

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static int f6091u0 = 255;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static int f6092v0 = 0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static int f6093w0 = 1;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static int f6094x0 = 0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static int f6095y0 = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static int f6096z0 = 0;
    public static int A0 = 0;
    public static int B0 = 0;
    public static int C0 = 0;
    public static int D0 = 0;
    public static int E0 = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6098b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6100c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6104e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f6106f = {new int[]{1, 34}, new int[]{2, 35}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 1}, new int[]{6, 38}, new int[]{17, 4}, new int[]{18, 3}, new int[]{19, 2}, new int[]{20, 18}, new int[]{21, 5}, new int[]{22, 6}, new int[]{23, 29}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6110h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[][] f6112i = {new int[]{1, 25}, new int[]{2, 3}, new int[]{3, 4}, new int[]{8, 1}, new int[]{9, 18}, new int[]{10, 21}, new int[]{11, 54}, new int[]{12, -1}, new int[]{13, 38}, new int[]{14, 18}, new int[]{15, 55}, new int[]{17, 34}, new int[]{18, 35}, new int[]{19, 32}, new int[]{20, 33}, new int[]{33, 9}, new int[]{34, 6}, new int[]{49, 29}, new int[]{50, 40}, new int[]{51, 41}, new int[]{52, 42}, new int[]{53, 43}, new int[]{54, 44}, new int[]{55, 45}, new int[]{56, 46}, new int[]{57, 47}, new int[]{58, 3}, new int[]{59, 4}, new int[]{60, -1}, new int[]{61, -1}, new int[]{129, 3}, new int[]{130, 4}, new int[]{131, 30}, new int[]{132, 31}, new int[]{144, 18}, new int[]{145, 26}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6114j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6116k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6118l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6120m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public o1.p f6122n = new k();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6124o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6126p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f6128q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6130r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6132s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f6134t = new l();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6135u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f6136v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Runnable f6137w = new m();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f6138x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f6139y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Runnable f6140z = new n();
    public Runnable A = new o();
    public int B = 0;
    public Runnable C = new p();
    public Runnable D = new q();
    public boolean E = false;
    public Runnable F = new r();
    public Runnable G = new s();
    public Runnable H = new a();
    public int I = -1;
    public boolean J = false;
    public int K = 0;
    public int L = 0;
    public boolean M = false;
    public int N = 0;
    public int O = 0;
    public int P = 0;
    public int Q = 0;
    public int R = 255;
    public int S = 254;
    public int T = 0;
    public boolean U = false;
    public final int V = 1;
    public final int W = 2;
    public final int X = 3;
    public final int Y = 4;
    public final int Z = 6;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f6097a0 = 8;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f6099b0 = 9;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f6101c0 = 10;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f6103d0 = 12;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f6105e0 = 23;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public o1.g0 f6107f0 = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f6109g0 = 0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f6111h0 = 0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f6113i0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f6115j0 = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Runnable f6117k0 = new f();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Runnable f6119l0 = new g();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f6121m0 = -1;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Runnable f6123n0 = new h();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f6125o0 = false;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public byte f6127p0 = 5;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Runnable f6129q0 = new i();

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Runnable f6131r0 = new j();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f6133s0 = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f.p().s("DataMain.sBlackScreen  " + u0.b.f17327j);
            int i2 = u0.b.f17327j;
            if (i2 == 1 && hl.this.T == 1) {
                z.k.s(227, 152, 4, 158, 0, 0, 0);
            } else if (i2 == 0 && hl.this.T == 0) {
                z.k.s(227, 152, 4, 158, 1, 0, 0);
            }
        }
    }

    public class b implements o1.o {
        public b() {
        }

        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 == 0) {
                z.k.s(227, 152, 4, 192, 1, 1, 0);
            } else if (i2 == 1) {
                z.k.s(227, 152, 4, 192, 1, 0, 0);
            }
            return true;
        }
    }

    public class c implements o1.o {
        public c() {
        }

        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 == 0) {
                z.k.s(227, 152, 4, 192, 2, 1, 0);
            } else if (i2 == 1) {
                z.k.s(227, 152, 4, 192, 2, 0, 0);
            }
            return true;
        }
    }

    public class d implements o1.o {
        public d() {
        }

        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 == 0) {
                z.k.s(227, 152, 4, 192, 3, 1, 0);
            } else if (i2 == 1) {
                z.k.s(227, 152, 4, 192, 3, 0, 0);
            }
            return true;
        }
    }

    public class e implements o1.o {
        public e() {
        }

        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 == 0) {
                z.k.s(227, 152, 4, 192, 4, 1, 0);
            } else if (i2 == 1) {
                z.k.s(227, 152, 4, 192, 4, 0, 0);
            }
            return true;
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f.p().t(LogType.CANBUS, "DataMain.sMcuOn =  " + u0.b.f17315f + "////////DataMain.sAccOn =  " + u0.b.f17301a0);
            z.k.s(227, 144, 2, 18, 0);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hl hlVar = hl.this;
            int i2 = hlVar.f6121m0;
            if (i2 >= 0) {
                hlVar.f6121m0 = i2 - 1;
            } else if (hlVar.R == 0 && y0.f.Q0 == 1) {
                hlVar.b3(true);
            }
            if (pt.f9195c != 6) {
                hl hlVar2 = hl.this;
                if (hlVar2.L == 0 && hlVar2.N == 1) {
                    o1.x.C(pt.f9201f, 125, new int[]{0}, null, null);
                    return;
                }
                return;
            }
            if (hl.this.L == 0 && u0.b.f17342o == 1) {
                st.a(0);
            }
            if (o1.u.S(a.b.Q) && hl.this.L == 0) {
                l0.b0.l0(5, 0);
                l0.b0.l0(5, 1);
            }
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hl hlVar = hl.this;
            hlVar.f6125o0 = true;
            hlVar.f6127p0 = (byte) 5;
            hlVar.f6098b = 0;
            l0.b0.b(hlVar.f6131r0);
            String str = SystemProperties.get("ro.fyt.platform", ProxyProperties.LOCAL_EXCL_LIST);
            if ("6521".equals(str)) {
                ToolsJni.cmd_31_fan_en(0);
                return;
            }
            if ("6316".equals(str) || "6312".equals(str)) {
                ToolsJni.cmd_251_Normal_Io_Set(13, 0);
            } else if ("6315".equals(str) || "6318".equals(str) || "6319".equals(str)) {
                ToolsJni.cmd_251_Normal_Io_Set(14, 0);
            } else {
                ToolsJni.cmd_251_Normal_Io_Set(5, 0);
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0181  */
        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 == 1) {
                hl hlVar = hl.this;
                if (hlVar.f6127p0 > 0) {
                    int i2 = pt.f9195c;
                    if (i2 == 5) {
                        if (hlVar.a3()) {
                            hl hlVar2 = hl.this;
                            hlVar2.x3(hlVar2.f6107f0.b(12, 0));
                            hl hlVar3 = hl.this;
                            hlVar3.t3(hlVar3.f6107f0.b(6, 0));
                            if (hl.this.f6107f0.b(8, 0) != 0 && SystemProperties.getInt("persist.sys.width", 0) != hl.this.f6107f0.b(8, 0)) {
                                SystemProperties.set("persist.sys.width", String.format(Locale.US, "%d", Integer.valueOf(hl.this.f6107f0.b(8, 0))));
                            }
                            hl hlVar4 = hl.this;
                            hlVar4.w3(hlVar4.f6107f0.b(8, 0));
                            if (hl.this.f6107f0.b(9, 0) != 0 && SystemProperties.getInt("persist.sys.height", 0) != hl.this.f6107f0.b(9, 0)) {
                                SystemProperties.set("persist.sys.height", String.format(Locale.US, "%d", Integer.valueOf(hl.this.f6107f0.b(9, 0))));
                            }
                            hl hlVar5 = hl.this;
                            hlVar5.v3(hlVar5.f6107f0.b(9, 0));
                            hl hlVar6 = hl.this;
                            hlVar6.u3(hlVar6.f6107f0.b(10, 0));
                        }
                    } else if (i2 == 11) {
                        hlVar.s3(hlVar.f6107f0.b(23, 0));
                        z.k.s(227, 144, 2, 32, 0);
                    }
                    if (hl.this.f6127p0 == 5) {
                        z.k.s(227, 144, 2, 18, 0);
                        z.k.s(227, 144, 2, 46, 5);
                    }
                    if (hl.this.f6127p0 == 4) {
                        z.k.s(227, 144, 2, 24, 0);
                        z.k.s(227, 144, 2, 18, 0);
                        z.k.s(227, 144, 2, 46, 16);
                    }
                    if (hl.this.f6127p0 == 3) {
                        z.k.s(227, 144, 2, 32, 0);
                        z.k.s(227, 144, 2, 18, 0);
                        z.k.s(227, 144, 2, 46, 17);
                    }
                    if (hl.this.f6127p0 == 2) {
                        z.k.s(227, 144, 2, 48, 0);
                        z.k.s(227, 144, 2, 18, 0);
                    }
                    if (hl.this.f6127p0 == 1) {
                        z.k.s(227, 144, 2, 46, 2);
                        z.k.s(227, 144, 2, 46, 3);
                        z.k.s(227, 144, 2, 46, 4);
                        z.k.s(227, 144, 2, 46, 151);
                    }
                } else {
                    hl hlVar7 = hl.this;
                    hlVar7.f6118l = -1;
                    l0.b0.p0(hlVar7.f6131r0);
                }
            } else {
                hl hlVar8 = hl.this;
                hlVar8.f6118l = -1;
                l0.b0.p0(hlVar8.f6131r0);
            }
            hl hlVar9 = hl.this;
            hlVar9.f6127p0 = (byte) (hlVar9.f6127p0 - 1);
        }
    }

    public class k implements o1.p {
        public k() {
        }

        @Override // o1.p
        public void d(Object obj) {
            if (obj == null) {
                return;
            }
            e.e.a unused = hl.f6090t0 = (e.e.a) obj;
            if (hl.this.L != 0) {
                if (hl.f6090t0.f1663a == 0) {
                    z.k.s(227, 151, 5, 1, (hl.f6090t0.f1664b >> 8) & 255, hl.f6090t0.f1664b & 255, (hl.f6090t0.f1665c >> 8) & 255, hl.f6090t0.f1665c & 255);
                } else if (hl.f6090t0.f1663a == 1) {
                    z.k.s(227, 151, 5, 0, (hl.f6090t0.f1664b >> 8) & 255, hl.f6090t0.f1664b & 255, (hl.f6090t0.f1665c >> 8) & 255, hl.f6090t0.f1665c & 255);
                }
            }
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f.p().t(LogType.CANBUS, "DataSound.sNaviSoundOn =  " + y0.f.Q0);
            hl hlVar = hl.this;
            int i2 = hlVar.f6132s;
            int i3 = y0.f.Q0;
            if (i2 != i3 && i3 == 1) {
                hlVar.f6121m0 = 9;
            }
            hlVar.f6132s = i3;
            if (hlVar.R == 0 && i3 == 0 && u0.b.m4 == 0) {
                hlVar.b3(false);
            }
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f.p().t(LogType.CANBUS, "sVaAudioOccupeid =  " + u0.b.m4);
            hl hlVar = hl.this;
            int i2 = hlVar.f6135u;
            int i3 = u0.b.m4;
            if (i2 != i3) {
                hlVar.f6135u = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (hlVar.R == 0) {
                    int i5 = u0.b.m4;
                    if (i5 != 0) {
                        if (i5 == 1) {
                            hlVar.b3(true);
                        }
                    } else if (y0.f.Q0 == 0) {
                        hlVar.b3(false);
                    }
                }
                int i6 = u0.b.m4;
                if (i6 == 0) {
                    hl hlVar2 = hl.this;
                    if (hlVar2.f6136v && u0.b.D == 13) {
                        z.k.s(227, 152, 4, 162, 1, hlVar2.S, 0);
                    }
                    hl.this.f6136v = false;
                    return;
                }
                if (i6 == 1 && o1.u.S(a.b.Q)) {
                    z.k.s(227, 151, 5, 1, 0, 10, 0, 10);
                    z.k.s(227, 151, 5, 0, 0, 10, 0, 10);
                    hl.this.f6136v = true;
                }
            }
        }
    }

    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f.p().t(LogType.CANBUS, "appId_prev =  " + hl.f6091u0 + "////////DataMain.sAppId =  " + u0.b.D + "////////caraudio =  " + hl.this.R);
            int i2 = hl.f6091u0;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 0 && i3 != 13 && i3 != 2) {
                    hl hlVar = hl.this;
                    if (hlVar.R == 0) {
                        int i4 = pt.f9195c;
                        if (i4 == 1 || i4 == 3 || i4 == 10) {
                            hlVar.r3(true);
                        } else {
                            z.k.s(227, 152, 4, 0, hl.f6092v0, 0, 0);
                        }
                    }
                    hl hlVar2 = hl.this;
                    if (hlVar2.f6138x) {
                        hlVar2.b3(false);
                    }
                }
                hl.f6091u0 = u0.b.D;
            }
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(hl.this.D);
        }
    }

    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hl hlVar = hl.this;
            int i2 = hlVar.B + 1;
            hlVar.B = i2;
            if (i2 < 30 || hlVar.R != 0) {
                return;
            }
            hlVar.r3(false);
        }
    }

    public class q implements Runnable {
        public q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hl hlVar = hl.this;
            if (hlVar.U) {
                if (hlVar.S == 255) {
                    o1.x.x(pt.f9201f, 1038, 0);
                } else {
                    o1.x.x(pt.f9201f, 1038, 1);
                }
            }
        }
    }

    public class r implements Runnable {
        public r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = h0.c.E;
            if (i2 == 3 || i2 == 4 || i2 == 5) {
                if (!o1.u.S(a.b.Q)) {
                    hl hlVar = hl.this;
                    if (hlVar.L != 1) {
                        if (hlVar.R == 0) {
                            hlVar.b3(true);
                            return;
                        }
                        return;
                    }
                }
                z.k.s(227, 151, 5, 1, 0, 10, 0, 10);
                z.k.s(227, 151, 5, 0, 0, 10, 0, 10);
                hl.this.b3(true);
                hl.this.E = true;
                return;
            }
            hl hlVar2 = hl.this;
            if (hlVar2.E) {
                if (!o1.u.S(a.b.Q)) {
                    o1.u.f(a.b.R);
                    hl.this.b3(false);
                }
                hl.this.E = false;
            } else if (hlVar2.R == 0) {
                hlVar2.b3(false);
            }
            hl hlVar3 = hl.this;
            if (hlVar3.f6109g0 == 1 && pt.f9203g[133] == 0 && hlVar3.L == 7 && y0.f.f18050i != 1 && hlVar3.f6111h0 == 1) {
                l0.b0.l0(12, 0);
                l0.b0.l0(12, 1);
            }
        }
    }

    public class s implements Runnable {
        public s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = h0.c.E;
            if (i2 == 3 || i2 == 4 || i2 == 5) {
                z.k.s(227, 152, 4, 159, 1, 0, 0);
            } else {
                z.k.s(227, 152, 4, 159, 0, 0, 0);
            }
        }
    }

    public final void A3(int i2) {
        st.z0(128, i2);
        f6094x0 = i2;
        int iB = this.f6107f0.b(3, 0);
        int i3 = f6094x0;
        if (iB != i3) {
            this.f6107f0.g(3, i3);
        }
    }

    @Override // k0.nt
    public int[] K2() {
        return new int[]{8, 8};
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void N2() {
        if (a3()) {
            return;
        }
        y0.f.C0 = 30;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr != null && iArr[0] == 69) {
            o1.x.C(pt.f9201f, 132, new int[]{1}, null, null);
        }
    }

    @Override // k0.nt
    public void S2() {
        if (!a3()) {
            e.e.f1662e.a(this.f6122n);
        }
        o1.y yVar = u0.c.f17381m;
        yVar.a(this.f6129q0, 1);
        yVar.a(this.A, 1);
        y0.g.f18105t.a(this.f6134t, 1);
        u0.c.G.a(this.f6137w, 1);
        o1.y yVar2 = h0.d.f2523a;
        yVar2.a(this.F, 1);
        u0.c.f17369a.a(this.f6140z, 1);
        u0.c.f17382n.a(this.H, 1);
        yVar2.a(this.G, 1);
        l0.b0.a(this.f6123n0);
        int i2 = SystemProperties.getInt("persist.sys.syu.dsp", 0);
        this.f6109g0 = i2;
        if (i2 == 0) {
            this.f8513a.f8825b = 1;
            n0.k4.f16510d.g3(true);
            y0.h.V(4);
            if (a.f.v() != null) {
                a.f.v().a(true);
            }
        }
        this.f6107f0.a();
        int i3 = pt.f9195c;
        if (i3 == 1 || i3 == 3 || i3 == 10) {
            q3(this.f6107f0.b(1, 2));
            z3(this.f6107f0.b(2, 1));
            A3(this.f6107f0.b(3, 0));
            y3(this.f6107f0.b(4, 0));
        } else {
            q3(this.f6107f0.b(1, 0));
        }
        int i4 = SystemProperties.getInt("ro.build.fytmanufacturer", 0);
        e.c.f1635f = null;
        e.c.f1636g = null;
        e.c.f1634e = null;
        e.c.f1638i = null;
        int i5 = pt.f9195c;
        if (i5 == 6 && i4 == 95) {
            this.f8513a.f8824a = null;
            l0.b0.b(this.f6119l0);
        } else if (i5 == 10) {
            e.c.f1635f = new b();
            e.c.f1636g = new c();
            e.c.f1634e = new d();
            e.c.f1638i = new e();
            this.f8513a.f8824a = new String[]{"com.syu.canbus"};
        } else {
            this.f8513a.f8824a = new String[]{"com.syu.canbus"};
        }
        ot otVar = this.f8513a;
        otVar.f8828e = 1;
        int i6 = pt.f9195c;
        if (i6 == 1 || i6 == 3 || i6 == 10) {
            otVar.f8829f = 1;
        } else {
            otVar.f8829f = 0;
        }
        otVar.f8830g = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8835l = 1;
        otVar.f8836m = new int[]{69};
        int i7 = pt.f9191a;
        if (i7 == 721346 || i7 == 786882 || i7 == 852418) {
            if (g.f.n(11) || g.f.n(9)) {
                if (SystemProperties.getInt("sys.fyt.cvbs_0.bus_width", 0) != 4) {
                    SystemProperties.set("sys.fyt.cvbs_0.bus_width", "4");
                    st.s0();
                    return;
                }
                return;
            }
            if (!g.f.n(13) || SystemProperties.getInt("sys.fyt.cvbs_2.bus_width", 0) == 4) {
                return;
            }
            SystemProperties.set("sys.fyt.cvbs_2.bus_width", "4");
            st.s0();
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        byte b2;
        int[][] iArr;
        int[][] iArr2;
        byte b3 = bArr[i2];
        if (b3 == 18) {
            int i5 = i2 + 2;
            st.z0(98, (bArr[i5] >> 6) & 1);
            st.z0(99, (bArr[i5] >> 5) & 1);
            if (a3() && u0.b.P == 0) {
                if (((bArr[i5] >> 6) & 1) == 1 || ((bArr[i5] >> 5) & 1) == 1) {
                    u0.d.d1(1);
                } else {
                    u0.d.d1(0);
                }
            }
            st.z0(100, (bArr[i5] >> 2) & 1);
            st.z0(101, (bArr[i5] >> 1) & 1);
            int i6 = (bArr[i5] >> 1) & 1;
            int i7 = (bArr[i5] >> 2) & 1;
            int[] iArr3 = pt.f9203g;
            if ((iArr3[122] == 1 && iArr3[119] == 2) || a3() || (i4 = pt.f9195c) == 11 || i4 == 12 || i4 == 13 || i4 == 14) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    l0.c0.b(i6, i7, 0);
                } else {
                    l0.c0.a(i6, i7, 0);
                }
            }
            st.z0(131, bArr[i2 + 3] & 255);
            int i8 = i2 + 4;
            st.z0(102, (bArr[i8] >> 2) & 1);
            if (a3()) {
                if (this.P != ((bArr[i8] >> 7) & 1)) {
                    int i9 = (bArr[i8] >> 7) & 1;
                    this.P = i9;
                    if (i9 == 0) {
                        if (o1.u.a0()) {
                            SystemProperties.set("persist.lesc.carui.accstate", "true");
                            l0.b0.l0(5, 0);
                            l0.b0.l0(5, 1);
                        }
                    } else if (i9 == 1 && SystemProperties.getBoolean("persist.lesc.carui.accstate", false) && !SystemProperties.getBoolean("sys.lsec.boot_ignore_carui", false)) {
                        if (!o1.u.a0()) {
                            o1.u.z();
                        }
                        SystemProperties.set("persist.lesc.carui.accstate", "false");
                    }
                }
                if (this.O != ((bArr[i8] >> 6) & 1)) {
                    int i10 = (bArr[i8] >> 6) & 1;
                    this.O = i10;
                    if (u0.b.f17352r0 == 0) {
                        if (i10 == 1) {
                            if (!o1.u.a0()) {
                                SystemProperties.set("persist.lesc.video.ignore", "true");
                                a.i.a0(200L);
                                this.M = true;
                                o1.u.z();
                            }
                            float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                            this.Q = y0.f.f18032c;
                            y0.h.t0((int) f2);
                        } else {
                            y0.h.t0(this.Q);
                            if (this.M && o1.u.a0()) {
                                a.i.a0(100L);
                                o1.u.k();
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                            }
                            this.M = false;
                        }
                    } else if (st.l0()) {
                        if (this.O == 1) {
                            u0.i.l3().h4(131072, true);
                            float f3 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                            this.Q = y0.f.f18032c;
                            y0.h.t0((int) f3);
                        } else {
                            u0.i.l3().h4(131072, false);
                            y0.h.t0(this.Q);
                        }
                    } else if (this.O == 1) {
                        st.a(1);
                    } else {
                        st.a(0);
                    }
                }
            }
            int i11 = (bArr[i8] >> 3) & 1;
            this.f6118l = i11;
            if (i11 == 1) {
                if (((bArr[i8] >> 2) & 1) == 0) {
                    st.z0(164, 1);
                    o1.x.C(pt.f9201f, 1049, new int[]{10, 0}, null, null);
                } else {
                    st.z0(164, 2);
                    o1.x.C(pt.f9201f, 1049, new int[]{10, 1}, null, null);
                }
            }
            st.z0(104, (bArr[i8] >> 0) & 1);
            st.z0(103, (bArr[i8] >> 1) & 1);
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                int i12 = i2 + 5;
                st.z0(1, (bArr[i12] >> 6) & 1);
                st.z0(2, (bArr[i12] >> 7) & 1);
            } else {
                int i13 = i2 + 5;
                st.z0(1, (bArr[i13] >> 7) & 1);
                st.z0(2, (bArr[i13] >> 6) & 1);
            }
            int i14 = i2 + 5;
            st.z0(3, (bArr[i14] >> 5) & 1);
            st.z0(4, (bArr[i14] >> 4) & 1);
            st.z0(5, (bArr[i14] >> 3) & 1);
            int i15 = i2 + 7;
            st.z0(123, bArr[i15] & 255);
            int i16 = bArr[i15] & 255;
            if (i16 == 0) {
                u0.d.A3(0);
                return;
            }
            u0.d.B3(SystemProperties.getInt("persist.fyt.temperature", 0) == 1 ? (((i16 * 9) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) | 268435456) & (-1) : (i16 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        }
        if (b3 == 24) {
            st.z0(105, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
            int i17 = i2 + 4;
            st.z0(106, bArr[i17] & 255);
            int iK = a.i.k("persist.fyt.oil_warning_value", 10);
            if (this.f6118l == 1) {
                if (bArr[i17] >= iK || bArr[i17] <= 0) {
                    st.z0(163, 0);
                    o1.x.C(pt.f9201f, 1049, new int[]{14, 0}, null, null);
                } else {
                    st.z0(163, 1);
                    o1.x.C(pt.f9201f, 1049, new int[]{14, 1}, null, null);
                }
            }
            st.z0(107, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255));
            st.z0(108, ((bArr[i2 + 8] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 10] & 255));
            int i18 = i2 + 7;
            st.j(bArr[i18] & 127, 0, (bArr[i18] >> 7) & 1, 50);
            return;
        }
        if (b3 == 36) {
            int i19 = bArr[i2 + 2] & 255;
            int i20 = i2 + 3;
            int i21 = bArr[i20] & 255;
            int i22 = i2 + 4;
            int i23 = bArr[i22] & 255;
            int i24 = bArr[i2 + 5] & 255;
            int i25 = bArr[i2 + 6] & 255;
            int i26 = bArr[i2 + 7] & 255;
            st.z0(80, i19 & 255);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i21 = bArr[i22] & 255;
                i23 = bArr[i20] & 255;
            }
            int i27 = i21 & 255;
            if (i27 == 0) {
                st.z0(27, -2);
            } else if (i27 == 254) {
                st.z0(27, -1);
            } else if (i27 != 255) {
                st.z0(27, i27);
            } else {
                st.z0(27, -3);
            }
            int i28 = i23 & 255;
            if (i28 == 0) {
                st.z0(28, -2);
            } else if (i28 == 254) {
                st.z0(28, -1);
            } else if (i28 != 255) {
                st.z0(28, i28);
            } else {
                st.z0(28, -3);
            }
            st.z0(49, (i24 >> 7) & 1);
            st.z0(20, (i24 >> 6) & 1);
            st.z0(19, (i24 >> 5) & 1);
            int i29 = i24 >> 4;
            st.z0(18, i29 & 1);
            st.z0(77, i29 & 15);
            st.z0(50, (i24 >> 3) & 1);
            st.z0(24, (i24 >> 2) & 1);
            st.z0(23, (i24 >> 1) & 1);
            int i30 = i24 >> 0;
            st.z0(22, i30 & 1);
            st.z0(87, i30 & 15);
            if (pt.f9195c == 8) {
                st.z0(21, 255 & i25);
            } else {
                st.z0(21, (i25 >> 4) & 15);
                st.z0(25, (i25 >> 0) & 15);
            }
            st.z0(12, (i26 >> 7) & 1);
            st.z0(13, (i26 >> 6) & 1);
            st.z0(11, (i26 >> 5) & 1);
            st.z0(65, (i26 >> 4) & 1);
            st.z0(16, (i26 >> 3) & 1);
            st.z0(37, (i26 >> 1) & 1);
            int i31 = i2 + 8;
            st.z0(29, (bArr[i31] >> 4) & 3);
            st.z0(30, (bArr[i31] >> 0) & 3);
            return;
        }
        if (b3 == 46) {
            byte b4 = bArr[i2 + 2];
            if (b4 == -105) {
                st.z0(133, bArr[i2 + 3] & 255);
                return;
            }
            if (b4 == -92) {
                int i32 = i2 + 3;
                st.z0(1042, ((bArr[i32] >> 6) & 3) | 256);
                st.z0(1042, ((bArr[i32] >> 2) & 3) | 512);
                st.z0(1042, ((bArr[i32] >> 0) & 3) | 1024);
                st.z0(1042, ((bArr[i2 + 4] >> 6) & 3) | 2048);
                return;
            }
            if (b4 == 9) {
                st.z0(188, bArr[i2 + 3] & 255);
                return;
            }
            if (b4 == 2) {
                st.z0(113, bArr[i2 + 3] & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(114, bArr[i2 + 4] & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(115, bArr[i2 + 5] & DhcpPacket.DHCP_DOMAIN_NAME);
                return;
            }
            if (b4 == 3) {
                st.z0(116, bArr[i2 + 3] & 255);
                st.z0(117, bArr[i2 + 4] & 255);
                st.z0(118, bArr[i2 + 5] & 255);
                return;
            }
            if (b4 == 4) {
                int i33 = i2 + 3;
                st.z0(119, bArr[i33] & 7);
                st.z0(120, (bArr[i33] >> 6) & 1);
                st.z0(121, (bArr[i33] >> 4) & 1);
                st.z0(122, (bArr[i33] >> 5) & 1);
                return;
            }
            if (b4 == 5) {
                st.z0(126, (bArr[i2 + 3] + 1) & 255);
                return;
            }
            switch (b4) {
                case 16:
                    st.z0(134, bArr[i2 + 3] & 255);
                    break;
                case 17:
                    st.z0(135, bArr[i2 + 3] & 255);
                    break;
                case 18:
                    st.z0(171, bArr[i2 + 3] & 255);
                    break;
                case 19:
                    st.z0(172, bArr[i2 + 3] & 255);
                    break;
                case 20:
                    int i34 = i2 + 3;
                    st.H0(bArr[i34] & 255);
                    st.z0(173, bArr[i34] & 255);
                    break;
            }
        }
        if (b3 == 51) {
            int i35 = this.f6098b + 1;
            this.f6098b = i35;
            st.z0(189, i35);
            st.z0(174, bArr[i2 + 2] & 255);
            st.z0(186, bArr[i2 + 3] & DhcpPacket.DHCP_DOMAIN_NAME);
            st.z0(175, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(176, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(177, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 9] & 255));
            st.z0(178, ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 11] & 255));
            st.z0(179, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 13] & 255));
            st.z0(180, ((bArr[i2 + 14] << 8) & 65280) | (bArr[i2 + 15] & 255));
            st.z0(181, ((bArr[i2 + 16] << 8) & 65280) | (bArr[i2 + 17] & 255));
            st.z0(182, ((bArr[i2 + 18] << 8) & 65280) | (bArr[i2 + 19] & 255));
            st.z0(183, ((bArr[i2 + 20] << 8) & 65280) | (bArr[i2 + 21] & 255));
            st.z0(184, ((bArr[i2 + 22] << 8) & 65280) | (bArr[i2 + 23] & 255));
            st.z0(185, (bArr[i2 + 27] & 255) | ((bArr[i2 + 25] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 26] << 8) & 65280));
            return;
        }
        if (b3 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b3 == 49) {
            int i36 = pt.f9195c;
            if (i36 == 11 || i36 == 12 || i36 == 13 || i36 == 14) {
                int i37 = i2 + 2;
                if (this.f6100c != ((bArr[i37] >> 6) & 1)) {
                    int i38 = (bArr[i37] >> 6) & 1;
                    this.f6100c = i38;
                    st.G0(i38);
                    a.f.p().t(LogType.CANBUS, "mbackCar  ==  " + this.f6100c);
                    if (u0.b.f17352r0 == 0) {
                        int i39 = this.f6100c;
                        if (i39 == 1) {
                            if (!this.M && !o1.u.a0()) {
                                this.M = true;
                                SystemProperties.set("persist.lesc.video.ignore", "true");
                                a.i.a0(200L);
                                o1.u.z();
                                float f4 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                                this.Q = y0.f.f18032c;
                                y0.h.t0((int) f4);
                            }
                        } else if (i39 == 0) {
                            if (this.M && o1.u.a0()) {
                                y0.h.t0(this.Q);
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                                o1.u.k();
                            }
                            this.M = false;
                        }
                    } else if (!st.l0()) {
                        st.a(this.f6100c);
                    } else if (((bArr[i37] >> 6) & 1) == 1) {
                        u0.i.l3().h4(131072, true);
                    } else {
                        u0.i.l3().h4(131072, false);
                    }
                }
            } else if (!a3()) {
                a.f.p().t(LogType.CANBUS, o1.b0.d(bArr, 0, bArr.length));
                if (pt.f9203g[119] != 2) {
                    st.a((bArr[i2 + 2] >> 6) & 1);
                } else if (((bArr[i2 + 2] >> 6) & 1) == 1) {
                    u0.i.l3().h4(131072, true);
                } else {
                    u0.i.l3().h4(131072, false);
                }
            }
            u0.d.D2((bArr[i2 + 3] & 255) / 20);
            u0.d.E2((bArr[i2 + 4] & 255) / 20);
            u0.d.F2((bArr[i2 + 5] & 255) / 20);
            u0.d.G2((bArr[i2 + 6] & 255) / 20);
            u0.d.R2((bArr[i2 + 7] & 255) / 20);
            u0.d.S2((bArr[i2 + 8] & 255) / 20);
            u0.d.T2((bArr[i2 + 9] & 255) / 20);
            u0.d.U2((bArr[i2 + 10] & 255) / 20);
            return;
        }
        switch (b3) {
            case 29:
                boolean z2 = o1.i.o().f16881b;
                break;
            case 30:
                int i40 = pt.f9195c;
                if (i40 == 9 || i40 == 14) {
                    int i41 = this.I;
                    int i42 = i2 + 2;
                    if (i41 != (bArr[i42] & 255)) {
                        if (i41 == 17 && bArr[i42] != 17 && !o1.u.S(a.b.Q)) {
                            o1.u.f(a.b.R);
                        }
                        b2 = 255;
                        this.I = bArr[i42] & 255;
                    } else {
                        b2 = 255;
                    }
                    st.z0(136, bArr[i42] & b2);
                    st.z0(137, bArr[i2 + 3] & b2);
                    if ((bArr[i42] & b2) == 0 || (bArr[i42] & b2) == 1 || (bArr[i42] & b2) == 2) {
                        st.z0(138, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                        st.z0(139, bArr[i2 + 6] & 255);
                        st.z0(140, bArr[i2 + 7] & 255);
                    } else if ((bArr[i42] & b2) == 15) {
                        st.z0(141, bArr[i2 + 4] & b2);
                        st.z0(142, bArr[i2 + 5] & b2);
                        st.z0(143, bArr[i2 + 6] & b2);
                        int i43 = i2 + 7;
                        st.z0(144, (bArr[i43] >> 0) & 1);
                        st.z0(145, (bArr[i43] >> 1) & 1);
                        st.z0(146, (bArr[i43] >> 2) & 1);
                        st.z0(147, (bArr[i43] >> 3) & 1);
                        st.z0(148, (bArr[i43] >> 4) & 1);
                        st.z0(149, (bArr[i43] >> 5) & 1);
                        st.z0(150, (bArr[i43] >> 6) & 1);
                        st.z0(151, (bArr[i43] >> 7) & 1);
                        st.z0(152, bArr[i2 + 8] & 255);
                    } else if ((bArr[i42] & b2) == 16) {
                        st.z0(141, bArr[i2 + 4] & b2);
                        st.z0(142, bArr[i2 + 5] & b2);
                        st.z0(143, b2 & bArr[i2 + 6]);
                        int i44 = i2 + 7;
                        st.z0(144, (bArr[i44] >> 0) & 1);
                        st.z0(145, (bArr[i44] >> 1) & 1);
                    } else if ((bArr[i42] & 255) == 18) {
                        st.z0(153, bArr[i2 + 4] & 255);
                        st.z0(154, bArr[i2 + 5] & 255);
                        st.z0(155, bArr[i2 + 6] & 255);
                        int i45 = i2 + 7;
                        st.z0(156, (bArr[i45] >> 0) & 1);
                        st.z0(157, (bArr[i45] >> 1) & 1);
                        st.z0(158, bArr[i2 + 8] & 255);
                    } else if ((bArr[i42] & 255) == 20) {
                        st.z0(159, bArr[i2 + 4] & 255);
                        st.z0(160, bArr[i2 + 5] & 255);
                    }
                }
                break;
            case 31:
                st.z0(161, bArr[i2 + 2] & 255);
                st.y0(162, new String(bArr, i2 + 3, 12, Charset.forName("ascii")));
                break;
            case 32:
                this.K = bArr[i2 + 2] & 255;
                int i46 = i2 + 3;
                st.z0(109, bArr[i46] & DhcpPacket.DHCP_DOMAIN_NAME);
                int i47 = bArr[i46] & DhcpPacket.DHCP_DOMAIN_NAME;
                if (!a3()) {
                    int i48 = this.L;
                    if (i48 != i47) {
                        this.L = i47;
                        if (this.f6109g0 == 1) {
                            n1.b bVarP = a.f.p();
                            LogType logType = LogType.CANBUS;
                            StringBuilder sb = new StringBuilder();
                            sb.append(" DataCanbus.DATA[U_CAR_BACKCAR_MUTE] =  ");
                            int[] iArr4 = pt.f9203g;
                            sb.append(iArr4[133]);
                            bVarP.t(logType, sb.toString());
                            if (iArr4[133] == 0 && pt.f9195c != 6) {
                                if (st.l0()) {
                                    if (this.L == 7) {
                                        y0.h.Y(1024, true);
                                        this.f6111h0 = 1;
                                    } else if (this.f6111h0 == 1) {
                                        y0.h.Y(1024, false);
                                        this.f6111h0 = 0;
                                    }
                                } else if (this.L == 7) {
                                    if (y0.f.f18050i != 1) {
                                        y0.h.u0(-5);
                                        this.f6111h0 = 1;
                                    }
                                } else if (this.f6111h0 == 1) {
                                    y0.h.u0(-5);
                                    this.f6111h0 = 0;
                                }
                            }
                        }
                        int i49 = this.L;
                        if (i49 == 7) {
                            this.f6114j |= 1;
                            if (pt.f9203g[119] != 2) {
                                if (pt.f9195c == 6) {
                                    st.a(1);
                                } else {
                                    o1.x.C(pt.f9201f, 125, new int[]{1}, null, null);
                                }
                            }
                        } else if (i49 == 1) {
                            int i50 = this.f6114j | 2;
                            this.f6114j = i50;
                            if (pt.f9195c == 6 && i50 == 3 && u0.b.f17342o == 1) {
                                st.a(0);
                                this.f6114j = 2;
                            }
                            if (!o1.u.S(a.b.Q)) {
                                this.J = true;
                                o1.u.f(a.b.R);
                            }
                        } else {
                            int i51 = this.f6114j;
                            if (i51 == 1) {
                                if (pt.f9203g[119] != 2) {
                                    if (pt.f9195c == 6) {
                                        st.a(0);
                                    } else {
                                        o1.x.C(pt.f9201f, 125, new int[]{0}, null, null);
                                    }
                                }
                            } else if (i51 != 2) {
                                if (pt.f9195c == 6 && i51 == 3 && u0.b.f17342o == 1) {
                                    st.a(0);
                                }
                                l0.b0.l0(5, 0);
                                l0.b0.l0(5, 1);
                                u0.b.f17306c.c(0);
                            } else if (o1.u.S(a.b.Q) && !this.f6136v) {
                                o1.u.k();
                            }
                            this.f6114j = 0;
                            this.J = false;
                        }
                    } else if (i48 == i47 && pt.f9195c == 5 && i48 == 1) {
                        this.f6114j |= 2;
                        Log.v("zed", "JumpPage.isAppTop(DataApp.sAppCarVideoPrefix) 2222222222= " + o1.u.S(a.b.Q));
                        if (!o1.u.S(a.b.Q)) {
                            this.J = true;
                            Log.v("zed", "JumpPage.activityByIntentName = 2222222222");
                            o1.u.f(a.b.R);
                        }
                    }
                } else if (this.L != i47) {
                    this.L = i47;
                    if (i47 == 0 && o1.u.S(a.b.Q)) {
                        z.k.s(227, 152, 4, 161, 1, 0, 0);
                    }
                }
                st.z0(110, (bArr[i46] >> 4) & 15);
                int i52 = i2 + 4;
                st.z0(111, (bArr[i52] >> 0) & 1);
                int i53 = pt.f9195c;
                if (i53 == 1 || i53 == 3 || i53 == 10) {
                    if (this.R != ((bArr[i52] >> 0) & 1)) {
                        int i54 = (bArr[i52] >> 0) & 1;
                        this.R = i54;
                        if (i54 == 1) {
                            st.z0(130, 0);
                            this.B = 0;
                            l0.b0.p0(this.C);
                            b3(false);
                        } else {
                            l0.b0.l0(5, 0);
                            l0.b0.l0(5, 1);
                            u0.b.f17306c.c(0);
                            int i55 = h0.c.E;
                            if (i55 == 3 || i55 == 4 || i55 == 5) {
                                b3(true);
                            }
                        }
                    }
                } else if (i53 == 2) {
                    if (this.R != ((bArr[i52] >> 0) & 1)) {
                        int i56 = (bArr[i52] >> 0) & 1;
                        this.R = i56;
                        if (i56 == 1) {
                            b3(false);
                        } else {
                            l0.b0.l0(5, 0);
                            l0.b0.l0(5, 1);
                            u0.b.f17306c.c(0);
                            int i57 = h0.c.E;
                            if (i57 == 3 || i57 == 4 || i57 == 5) {
                                b3(true);
                            }
                        }
                    }
                } else if (this.R != ((bArr[i52] >> 0) & 1)) {
                    int i58 = (bArr[i52] >> 0) & 1;
                    this.R = i58;
                    if (i58 == 1) {
                        b3(false);
                    } else {
                        int i59 = h0.c.E;
                        if (i59 == 3 || i59 == 4 || i59 == 5) {
                            b3(true);
                        }
                    }
                }
                if (pt.f9191a == 721346) {
                    int i60 = i2 + 5;
                    st.z0(112, bArr[i60] & 255);
                    st.F0(bArr[i60] & 255);
                } else {
                    int i61 = i2 + 5;
                    st.z0(112, bArr[i61] & 255);
                    this.S = bArr[i61] & 255;
                }
                int i62 = i2 + 6;
                if (this.T != ((bArr[i62] >> 1) & 1)) {
                    if (((bArr[i62] >> 1) & 1) == 1 && u0.b.f17327j == 1) {
                        l0.b0.l0(25, 0);
                        l0.b0.l0(25, 1);
                    }
                    this.T = (bArr[i62] >> 1) & 1;
                }
                st.z0(167, (bArr[i2 + 7] >> 4) & 1);
                this.U = true;
                break;
            case 33:
                byte b5 = bArr[i2 + 2];
                byte b6 = bArr[i2 + 3];
                this.f6104e = b5 & 255;
                int i63 = 0;
                while (true) {
                    iArr = this.f6106f;
                    if (i63 < iArr.length) {
                        int i64 = this.f6104e;
                        if (i64 != iArr[i63][0]) {
                            i63++;
                        } else if (i64 != 0) {
                            this.f6102d = i63;
                        }
                    }
                }
                int i65 = b6 & 255;
                if (i65 != 1) {
                    if (i65 == 0) {
                        int i66 = this.f6102d;
                        if (i66 < iArr.length && i66 != 255) {
                            l0.b0.l0(iArr[i66][1], 1);
                        }
                        this.f6102d = 255;
                    }
                } else if (i63 < iArr.length) {
                    l0.b0.l0(iArr[i63][1], 0);
                }
                break;
            case 34:
                byte b7 = bArr[i2 + 2];
                byte b8 = bArr[i2 + 3];
                this.f6110h = b7 & 255;
                int i67 = 0;
                while (true) {
                    iArr2 = this.f6112i;
                    if (i67 < iArr2.length) {
                        int i68 = this.f6110h;
                        if (i68 != iArr2[i67][0]) {
                            i67++;
                        } else if (i68 != 0) {
                            this.f6108g = i67;
                        }
                    }
                }
                int i69 = this.f6110h;
                if (i69 != 14) {
                    if (i69 != 34) {
                        if (i69 != 60) {
                            if (i69 != 61) {
                                int i70 = b8 & 255;
                                if (i70 != 1) {
                                    if (i70 == 0) {
                                        int i71 = this.f6108g;
                                        if (i71 < iArr2.length && i71 != 255) {
                                            l0.b0.l0(iArr2[i71][1], 1);
                                        }
                                        this.f6108g = 255;
                                    }
                                } else if (i67 < iArr2.length) {
                                    l0.b0.l0(iArr2[i67][1], 0);
                                }
                            } else if ((b8 & 255) == 1) {
                                if (!o1.u.S(a.b.Q)) {
                                    o1.u.f(a.b.R);
                                } else if (o1.u.S(a.b.Q)) {
                                    o1.u.k();
                                }
                            }
                            break;
                        } else if ((b8 & 255) == 1 && !o1.u.S(a.b.Q)) {
                            o1.u.f(a.b.R);
                            break;
                        }
                    } else {
                        if ((b8 & 255) == 1) {
                            u0.d.u1();
                        }
                        break;
                    }
                } else {
                    if ((b8 & 255) == 1) {
                        int i72 = h0.c.E;
                        if (i72 != 3) {
                            if (i72 == 4) {
                                l0.b0.l0(18, 0);
                                l0.b0.l0(18, 1);
                                break;
                            } else if (i72 != 5) {
                            }
                        }
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    }
                    break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f6107f0.j();
        o1.y yVar = u0.c.f17381m;
        yVar.d(this.f6129q0);
        yVar.d(this.A);
        o1.y yVar2 = u0.c.f17369a;
        yVar2.d(this.f6140z);
        e.e.f1662e.d(this.f6122n);
        y0.g.f18105t.d(this.f6134t);
        l0.b0.p0(this.D);
        yVar2.d(this.f6140z);
        u0.c.f17382n.d(this.H);
        o1.y yVar3 = h0.d.f2523a;
        yVar3.d(this.F);
        yVar3.d(this.G);
        u0.c.G.d(this.f6137w);
        l0.b0.o0(this.f6123n0);
        l0.b0.p0(this.f6119l0);
        int i2 = SystemProperties.getInt("persist.sys.syu.dsp", 0);
        this.f6109g0 = i2;
        if (i2 == 0) {
            this.f8513a.f8825b = 0;
            n0.k4.f16510d.g3(false);
            y0.h.V(4);
            if (a.f.v() != null) {
                a.f.v().a(false);
            }
        }
        int i3 = pt.f9191a;
        if (i3 == 721346 || i3 == 786882 || i3 == 852418) {
            if (g.f.n(11) || g.f.n(9)) {
                if (SystemProperties.getInt("sys.fyt.cvbs_0.bus_width", 0) == 4) {
                    SystemProperties.set("sys.fyt.cvbs_0.bus_width", ProxyProperties.LOCAL_EXCL_LIST);
                }
            } else if (g.f.n(13) && SystemProperties.getInt("sys.fyt.cvbs_2.bus_width", 0) == 4) {
                SystemProperties.set("sys.fyt.cvbs_2.bus_width", ProxyProperties.LOCAL_EXCL_LIST);
                st.s0();
            }
        }
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 191) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            int i3 = iArr[0];
            if (i3 == 0) {
                q3(iArr[1]);
            }
            switch (i3) {
                case i.a.Theme_actionModeShareDrawable /* 241 */:
                    z3(iArr[1]);
                    break;
                case i.a.Theme_actionModeFindDrawable /* 242 */:
                    A3(iArr[1]);
                    break;
                case i.a.Theme_actionModeWebSearchDrawable /* 243 */:
                    y3(iArr[1]);
                    break;
                case i.a.Theme_actionModePopupWindowStyle /* 244 */:
                    x3(iArr[1]);
                    break;
                case i.a.Theme_preferenceFragmentStyle /* 245 */:
                    u3(iArr[1]);
                    break;
                case i.a.Theme_preferencePanelStyle /* 246 */:
                    s3(iArr[1]);
                    break;
                default:
                    if (iArr[0] == 151 && this.f6109g0 == 1) {
                        y0.h.l(iArr[1]);
                    }
                    if (pt.f9191a == 721346 && iArr[0] == 128) {
                        st.z0(189, 0);
                    }
                    z.k.s(227, 152, 4, iArr[0], iArr[1], iArr[2], iArr[3]);
                    break;
            }
        }
        if (i2 == 1) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (a3()) {
                z.k.s(227, 152, 4, 161, iArr[0], 0, 0);
                return;
            }
            int i4 = pt.f9195c;
            if (i4 == 11 || i4 == 12 || i4 == 13 || i4 == 14) {
                z.k.s(227, 152, 4, 162, iArr[0], 0, 0);
                return;
            }
            if (this.J) {
                return;
            }
            z.k.s(227, 152, 4, 162, 1, this.S, 0);
            int i5 = pt.f9195c;
            if (i5 == 1 || i5 == 3 || i5 == 10) {
                st.z0(130, 0);
                this.B = 0;
                l0.b0.p0(this.C);
                return;
            }
            return;
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (pt.f9195c != 5) {
                z.k.s(227, 151, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                return;
            } else if (a3()) {
                z.k.s(227, 151, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                return;
            } else {
                if (iArr[0] == 2) {
                    z.k.s(227, 151, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                    return;
                }
                return;
            }
        }
        if (i2 == 3) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, 144, 2, 46, 2);
            z.k.s(227, 144, 2, 46, 3);
            z.k.s(227, 144, 2, 46, 4);
            return;
        }
        if (i2 != 4) {
            if (i2 == 10) {
                if (iArr == null || iArr.length <= 0) {
                    return;
                }
                this.N = iArr[0];
                return;
            }
            if (i2 == 11) {
                if ((iArr[0] & 255) == 251) {
                    t3(iArr[1]);
                    return;
                }
                return;
            }
            if (i2 == 45) {
                w3(iArr[0]);
                v3(iArr[1]);
                return;
            }
            if (i2 == 1029) {
                if (T2(iArr, 2)) {
                    int iW = (iArr[1] * 1920) / a.f.w();
                    int i6 = (iArr[2] * MediaProperties.HEIGHT_720) / a.f.i();
                    if (iArr[0] == 0) {
                        z.k.s(227, 151, 5, 1, (iW >> 8) & 255, iW & 255, (i6 >> 8) & 255, i6 & 255);
                        return;
                    } else {
                        if (iArr[0] == 1) {
                            z.k.s(227, 151, 5, 0, (iW >> 8) & 255, iW & 255, (i6 >> 8) & 255, i6 & 255);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            switch (i2) {
                case 1032:
                    a.f.p().t(LogType.CANBUS, "C_CANBUSDVR_CMD = 11111111111111111111111");
                    z.k.s(227, 152, 4, 162, 4, this.S, 0);
                    break;
                case 1033:
                    a.f.p().t(LogType.CANBUS, "C_CANBUS_AUDI_CAR_TYPE = 22222222222");
                    z.k.s(227, 152, 4, 163, iArr[0] | 128, 0, 0);
                    break;
                case 1034:
                    a.f.p().t(LogType.CANBUS, "C_CANBUS_BENZ_BUTTON = " + iArr[0]);
                    int i7 = (iArr[0] >> 8) & 255;
                    if (i7 == 0) {
                        z.k.s(227, 152, 4, 164, 0, 0, 0);
                        break;
                    } else if (i7 == 1) {
                        z.k.s(227, 152, 4, 164, 5, iArr[0] & 255, 0);
                        break;
                    } else if (i7 == 2) {
                        z.k.s(227, 152, 4, 164, 6, iArr[0] & 255, 0);
                        break;
                    } else if (i7 == 4) {
                        z.k.s(227, 152, 4, 164, 7, iArr[0] & 255, 0);
                        break;
                    } else if (i7 == 8) {
                        z.k.s(227, 152, 4, 164, 8, iArr[0] & 255, 0);
                        break;
                    } else if (i7 == 16) {
                        if ((iArr[0] & 255) == 1) {
                            z.k.s(227, 152, 4, 164, 3, 0, 0);
                        } else if ((iArr[0] & 255) == 2) {
                            z.k.s(227, 152, 4, 164, 4, 0, 0);
                        }
                        break;
                    } else if (i7 == 32) {
                        if ((iArr[0] & 255) == 1) {
                            z.k.s(227, 152, 4, 164, 1, 0, 0);
                        } else if ((iArr[0] & 255) == 2) {
                            z.k.s(227, 152, 4, 164, 2, 0, 0);
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public boolean a3() {
        return st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18");
    }

    public final void b3(boolean z2) {
        if (this.f6138x == z2) {
            return;
        }
        this.f6138x = z2;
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

    public final void q3(int i2) {
        st.z0(124, i2);
        f6092v0 = i2;
        int iB = this.f6107f0.b(1, 0);
        int i3 = f6092v0;
        if (iB != i3) {
            this.f6107f0.g(1, i3);
        }
    }

    public final void r3(boolean z2) {
        if (f6095y0 == 1 && f6092v0 == 2) {
            z2 = false;
        }
        if (z2) {
            st.z0(130, 1);
            l0.b0.b(this.C);
        }
        this.B = 0;
        int i2 = f6092v0;
        if (i2 == 0 || i2 == 1) {
            z.k.s(227, 152, 4, 0, i2, 0, 0);
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                return;
            }
            int i3 = f6094x0;
            if (i3 == 1) {
                z.k.s(227, 152, 4, 0, i2, 4, f6093w0);
                return;
            } else {
                if (i3 == 0) {
                    z.k.s(227, 152, 4, 0, i2, 3, f6093w0);
                    return;
                }
                return;
            }
        }
        if (f6095y0 == 1) {
            z.k.s(227, 152, 4, 0, i2, 0, f6093w0);
            return;
        }
        int i4 = f6094x0;
        if (i4 == 1) {
            z.k.s(227, 152, 4, 0, i2, 2, f6093w0);
        } else if (i4 == 0) {
            z.k.s(227, 152, 4, 0, i2, 1, f6093w0);
        }
    }

    public final void s3(int i2) {
        st.z0(190, i2);
        E0 = i2;
        if (this.f6107f0.b(23, 0) != E0) {
            SystemProperties.set("persist.sys.allscreenon", String.format(Locale.US, "%d", Integer.valueOf(E0)));
            this.f6107f0.g(23, E0);
        }
    }

    public final void t3(int i2) {
        st.z0(166, i2);
        f6096z0 = i2;
        int iB = this.f6107f0.b(6, 0);
        int i3 = f6096z0;
        if (iB != i3) {
            this.f6107f0.g(6, i3);
            SystemProperties.set("persist.sys.penneltype", String.format(Locale.US, "%d", Integer.valueOf(f6096z0)));
        }
    }

    public final void u3(int i2) {
        st.z0(170, 65535 & i2);
        C0 = i2;
        f1.o oVarG = f1.o.g();
        if (oVarG != null && oVarG.m()) {
            if (i2 == 1) {
                oVarG.j(11, 4, 112, 0, 0);
            } else {
                oVarG.j(11, 4, 0, 0, 0);
            }
        }
        int iB = this.f6107f0.b(10, 0);
        int i3 = C0;
        if (iB != i3) {
            this.f6107f0.g(10, i3);
        }
    }

    public final void v3(int i2) {
        st.z0(169, 65535 & i2);
        B0 = i2;
        if (this.f6107f0.b(9, 0) != B0) {
            SystemProperties.set("persist.sys.height", String.format(Locale.US, "%d", Integer.valueOf(B0)));
            this.f6107f0.g(9, B0);
        }
    }

    public final void w3(int i2) {
        st.z0(168, 65535 & i2);
        A0 = i2;
        if (this.f6107f0.b(8, 0) != A0) {
            SystemProperties.set("persist.sys.width", String.format(Locale.US, "%d", Integer.valueOf(A0)));
            this.f6107f0.g(8, A0);
        }
    }

    public final void x3(int i2) {
        st.z0(165, i2);
        D0 = i2;
        int iB = this.f6107f0.b(12, 0);
        int i3 = D0;
        if (iB != i3) {
            this.f6107f0.g(12, i3);
        }
    }

    public final void y3(int i2) {
        st.z0(129, i2);
        f6095y0 = i2;
        int iB = this.f6107f0.b(4, 0);
        int i3 = f6095y0;
        if (iB != i3) {
            this.f6107f0.g(4, i3);
        }
    }

    public final void z3(int i2) {
        st.z0(127, i2);
        f6093w0 = i2;
        int iB = this.f6107f0.b(2, 0);
        int i3 = f6093w0;
        if (iB != i3) {
            this.f6107f0.g(2, i3);
        }
    }
}
