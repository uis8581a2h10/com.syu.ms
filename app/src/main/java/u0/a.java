package u0;

import android.net.ProxyProperties;
import android.os.SystemProperties;
import android.util.Log;
import o1.j;
import o1.s0;
import o1.z;
import z.k;

/* JADX INFO: loaded from: classes2.dex */
public class a implements h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f17288h = new int[20];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Runnable f17289a = new RunnableC0112a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f17290b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17291c = 1000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f17292d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17293e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile int f17294f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Runnable f17295g = new c();

    /* JADX INFO: renamed from: u0.a$a, reason: collision with other inner class name */
    public class RunnableC0112a implements Runnable {
        public RunnableC0112a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17338m1 != 1) {
                k.s(1, 170, 85);
                if (y0.f.f18076v) {
                    int[] iArr = new int[3];
                    iArr[0] = 1;
                    iArr[1] = 0;
                    iArr[2] = y0.f.f18072t == 0 ? i.a.Theme_preferenceFragmentStyle : i.a.Theme_preferencePanelStyle;
                    k.s(iArr);
                }
            }
            o1.k.a().postDelayed(this, 1000L);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17297a = 7;

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (h0.c.E) {
                case 0:
                    this.f17297a = 0;
                    break;
                case 1:
                    this.f17297a = 3;
                    break;
                case 2:
                    this.f17297a = 1;
                    break;
                case 3:
                    this.f17297a = 6;
                    break;
                case 4:
                    this.f17297a = 4;
                    break;
                case 5:
                    this.f17297a = 5;
                    break;
                case 6:
                    this.f17297a = 2;
                    break;
            }
            k.s(1, 55, this.f17297a);
            if (h0.c.G != 1 || u0.b.D == 2) {
                return;
            }
            a.this.c(2);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f17293e > 0) {
                a.e(a.this);
                o1.k.a().removeCallbacks(a.this.f17295g);
                if (a.this.f17293e > 0 || a.this.f17294f == -1 || a.this.f17294f == u0.b.O) {
                    y0.h.w();
                    Log.d("Qin", "syncMcuState =======last :" + String.format("%02X ", Integer.valueOf(u0.b.O)) + " to sMcuState " + String.format("%02X ", Integer.valueOf(a.this.f17294f)));
                    return;
                }
                Log.d("Qin", "to mcu <------2-----= " + String.format("%02X ", Integer.valueOf(a.this.f17294f)));
                k.s(1, 0, a.this.f17294f);
                o1.k kVarA = o1.k.a();
                a aVar = a.this;
                kVarA.postDelayed(aVar.f17295g, aVar.f17291c);
            }
        }
    }

    static {
        for (int i2 = 0; i2 < 20; i2++) {
            f17288h[i2] = 27;
        }
        h();
    }

    public static /* synthetic */ int e(a aVar) {
        int i2 = aVar.f17293e;
        aVar.f17293e = i2 - 1;
        return i2;
    }

    public static void h() {
        int[] iArr = f17288h;
        iArr[1] = 18;
        iArr[2] = 23;
        iArr[3] = 25;
        iArr[4] = 16;
        iArr[5] = 21;
        iArr[6] = 17;
        iArr[7] = 24;
        iArr[8] = 26;
        iArr[9] = 40;
        iArr[10] = 41;
        iArr[11] = 35;
        iArr[12] = 36;
        iArr[13] = 37;
        iArr[14] = 39;
        iArr[15] = 42;
        iArr[16] = 43;
        iArr[17] = 44;
    }

    @Override // u0.h
    public void a() {
        j.b(o1.k.a(), this.f17289a, 0L);
        h0.d.f2523a.a(this.f17290b, 1);
    }

    @Override // u0.h
    public void b() {
        j.e(o1.k.a(), this.f17289a);
        h0.d.f2523a.d(this.f17290b);
    }

    @Override // u0.h
    public void c(int i2) {
        int i3;
        Log.e("Qin", "========>>>> to Appid : " + i2);
        Log.e("Qin", "========>>>> Appid DataBt.sPhoneWork: " + h0.c.G + " DataBt.weCatState: " + h0.c.f2509m0 + " DataBt.phoneVoice: " + h0.c.U);
        synchronized (this.f17292d) {
            boolean z2 = SystemProperties.getBoolean("syu.bt.show.pip", false);
            boolean z3 = true;
            boolean z4 = h0.c.G == 1 || h0.c.f2509m0 || h0.c.U == 1;
            if (i.l3().f17479x || z4 || (i3 = u0.b.D) != 10 || i2 == i3 || !u0.b.G3) {
                z3 = false;
            }
            if (z4) {
                i2 = 2;
            } else if (i.l3().f17479x) {
                i2 = 15;
            }
            u0.b.F = i2;
            if (u0.b.f17315f != 0 && u0.b.f17301a0 != 0 && (u0.b.S3 != 0 || u0.b.f17321h == 0)) {
                a.f.p().s("CmdMain appId = " + i2 + "  last : " + u0.b.C);
                if (!z2 && z3) {
                    a.i.K(10);
                    a.i.C(u0.b.E3);
                    u0.b.G3 = false;
                    h hVar = u0.b.f17306c;
                    if (hVar instanceof a) {
                        ((a) hVar).i(null);
                    }
                } else if (z2 && i2 == 10) {
                    SystemProperties.set("syu.bt.show.pip", "false");
                }
                if (i2 == -1) {
                    int i4 = u0.b.C;
                    if (i2 != i4) {
                        c(i4);
                    }
                } else if (i2 >= 0 && i2 < 20) {
                    d.s(i2);
                    int i5 = u0.b.D;
                    if (i5 == 2 && i2 != i5) {
                        u0.b.A3 = null;
                    }
                    Log.e("Qin", "-------------UI Change AppId to " + i2);
                    g(i2);
                    a.i.a0(200L);
                    y0.f.f18029b.a(i2);
                    z zVar = u0.c.f17370b;
                    if (zVar.b() > 0) {
                        zVar.c(Integer.valueOf(i2));
                    }
                }
                return;
            }
            a.f.p().s("切换通道条件不满足，返回！！！DataMain.sMcuOn = " + u0.b.f17315f + " DataMain.sAccOn = " + u0.b.f17301a0);
        }
    }

    public final void g(int i2) {
        int i3 = f17288h[i2];
        k.s(1, 0, i3);
        if (u0.b.y4 == 0) {
            synchronized (this.f17295g) {
                this.f17294f = i3;
                this.f17293e = 5;
                o1.k.a().removeCallbacks(this.f17295g);
                o1.k.a().postDelayed(this.f17295g, this.f17291c);
            }
        }
    }

    public void i(String str) {
        if (str == null || str.isEmpty() || a.i.v(str)) {
            if (str == null || str.isEmpty()) {
                u0.b.E3 = null;
                str = ProxyProperties.LOCAL_EXCL_LIST;
            } else if (a.i.v(str)) {
                u0.b.E3 = str;
            }
            SystemProperties.set("persist.sys.syu.thirdplayer", str);
            if (str.equalsIgnoreCase("com.syu.carlink")) {
                return;
            }
            s0.F("sys.carlink.type", "0");
        }
    }
}
