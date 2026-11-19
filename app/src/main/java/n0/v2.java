package n0;

import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class v2 extends n0.a {
    public g D;
    public Runnable E = new a();
    public final Runnable F = new b();
    public final Runnable G = new c();
    public final Runnable H = new d();
    public ClipboardManager C = (ClipboardManager) App.c().getSystemService(Context.CLIPBOARD_SERVICE);

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent intent = new Intent("com.syu.send_ava");
            intent.putExtra("data", w0.d.f17792i);
            intent.putExtra("rds", w0.d.H);
            intent.putExtra("ps", w0.d.I);
            App.c().sendBroadcast(intent);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 10) {
                Intent intent = new Intent("com.microntek.irkeyDown");
                intent.putExtra("keyCode", 45);
                App.c().sendBroadcast(intent);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 10) {
                Intent intent = new Intent("com.microntek.irkeyDown");
                intent.putExtra("keyCode", 46);
                App.c().sendBroadcast(intent);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17321h == 0 && u0.b.f17301a0 == 1) {
                v2.this.C.setPrimaryClip(ClipData.newPlainText("standby", "xyz:star"));
            } else if (u0.b.f17321h == 1 || u0.b.f17301a0 == 0) {
                v2.this.C.setPrimaryClip(ClipData.newPlainText("standby", "xyz:stop"));
            }
        }
    }

    public class e implements c.g.a {
        public e() {
        }

        @Override // c.g.a
        public boolean a() {
            try {
                v2.this.C.setPrimaryClip(ClipData.newPlainText("standby", "xyz:swc"));
                return true;
            } catch (Exception unused) {
                return true;
            }
        }
    }

    public class f extends c.e {
        public f() {
        }

        @Override // c.e
        public boolean e(int i2) {
            o1.u.i();
            return true;
        }

        @Override // c.e
        public boolean f(int i2, int i3) {
            return false;
        }
    }

    public class g extends BroadcastReceiver {
        public g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("com.syu.Turkey_Va".equals(intent.getAction())) {
                int[] intArrayExtra = intent.getIntArrayExtra("ints");
                float[] floatArrayExtra = intent.getFloatArrayExtra("flts");
                String[] stringArrayExtra = intent.getStringArrayExtra("strs");
                int intExtra = intent.getIntExtra("data1", 0);
                intent.getStringExtra("str0");
                if (intArrayExtra[0] != 120) {
                    u0.g.b(intArrayExtra, floatArrayExtra, stringArrayExtra);
                    return;
                }
                if (intExtra == 0) {
                    o1.u.t0();
                    return;
                }
                if (intExtra == 1) {
                    o1.u.x0();
                    return;
                }
                if (intExtra == 2) {
                    o1.u.s();
                    return;
                }
                if (intExtra == 3) {
                    o1.u.p();
                } else if (intExtra == 4) {
                    o1.u.i();
                } else {
                    if (intExtra != 5) {
                        return;
                    }
                    o1.u.c1();
                }
            }
        }

        public /* synthetic */ g(v2 v2Var, a aVar) {
            this();
        }
    }

    @Override // n0.d4
    public void C3() {
        u0.c.f17379k.d(this.H);
        u0.c.f17381m.d(this.H);
        z.c.f18178b.d(this.F);
        z.c.f18177a.d(this.G);
        if (V3()) {
            w0.e.f17810a.d(this.E);
            w0.e.f17812c.d(this.E);
        }
        super.C3();
    }

    @Override // n0.a, n0.d4
    public void L3() {
        k4.f16509c = "STL";
        m1.a.f13559d = 256;
        u0.b.k2 = true;
    }

    public boolean V3() {
        return o1.u.k0(App.c().getApplicationContext(), "com.ava.car") || o1.u.k0(App.c().getApplicationContext(), "com.ava.acessbilityapplication");
    }

    public final void W3() {
        this.D = new g(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.syu.Turkey_Va");
        App.c().registerReceiver(this.D, intentFilter);
    }

    @Override // n0.a, n0.d4
    public void X2() throws Throwable {
        super.X2();
        if (V3()) {
            W3();
            c.g.b().h(7, new e());
            w0.e.f17810a.a(this.E, 0);
            w0.e.f17812c.a(this.E, 0);
        }
        c.f.e().k(589, new f());
    }

    @Override // n0.a, n0.d4
    public void j3() {
        super.j3();
        u0.c.f17379k.a(this.H, 1);
        u0.c.f17381m.a(this.H, 1);
        z.c.f18178b.a(this.F, 0);
        z.c.f18177a.a(this.G, 0);
    }
}
