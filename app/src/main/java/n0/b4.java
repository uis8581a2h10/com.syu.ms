package n0;

import android.net.LinkCapabilities;
import android.view.View;
import ui.Bar;

/* JADX INFO: loaded from: classes2.dex */
public class b4 extends n0.a {

    public class a implements ui.a.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16376a = 24;

        public a() {
        }

        @Override // ui.a.g
        public int a() {
            return this.f16376a;
        }

        @Override // ui.a.g
        public String b(int i2, int i3) {
            if (i2 >= 2000) {
                String str = "ui/vol/daisi/2000/";
                this.f16376a = 45;
                return str;
            }
            if (i2 >= 1400) {
                String str2 = "ui/vol/daisi/1920/";
                this.f16376a = 38;
                return str2;
            }
            if (i2 > 1060) {
                String str3 = "ui/vol/daisi/1280/";
                this.f16376a = 28;
                return str3;
            }
            String str4 = "ui/vol/daisi/1024/";
            this.f16376a = 24;
            return str4;
        }
    }

    public class b implements Bar.a {
        public b() {
        }

        @Override // ui.Bar.a
        public void a(int i2, boolean z2) {
            if (z2) {
                y0.h.u0(i2);
            }
        }

        @Override // ui.Bar.a
        public void b() {
            ui.b bVarV = a.f.v();
            if (bVarV instanceof ui.a) {
                ((ui.a) bVarV).o();
            }
        }

        @Override // ui.Bar.a
        public void c() {
        }

        @Override // ui.Bar.a
        public void d() {
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y0.h.u0(-5);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ui.a f16380a;

        public d(ui.a aVar) {
            this.f16380a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ui.a aVar = this.f16380a;
            if (aVar != null) {
                aVar.s(y0.f.f18032c, y0.f.f18050i == 1);
            }
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f16382a;

        public e(Runnable runnable) {
            this.f16382a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            o1.m.a().post(this.f16382a);
        }
    }

    public class f implements ui.a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f16384a;

        public f(Runnable runnable) {
            this.f16384a = runnable;
        }

        @Override // ui.a.f
        public void a(boolean z2) {
            if (!z2) {
                u0.c.f17369a.d(this.f16384a);
                return;
            }
            u0.c.f17369a.a(this.f16384a, 0);
            y0.g.f18089d.a(this.f16384a, 1);
            y0.g.f18090e.a(this.f16384a, 1);
        }
    }

    @Override // n0.a, n0.d4
    public void L3() {
        super.L3();
        h0.c.f2503j0 = 0;
        k4.f16509c = "DAIS";
        m1.a.f13559d = 323;
        z0.d.f(LinkCapabilities.Role.DEFAULT, z0.c.class);
    }

    public final void V3() {
        a aVar = new a();
        ui.a aVarA = new ui.a.d().p(aVar.b(a.f.w(), a.f.i())).h(48).u(0).l("unmute.png").g("mute.png").f("bt_call.png").e("bt_call_mute.png").c("bar.png").d("bar_p.png").k("node.png").b("bk.png").o(y0.f.f18044g).i(true).t(aVar.a()).m(new c()).n(new b()).a();
        aVarA.p(aVar);
        aVarA.r(3);
        aVarA.q(new f(new e(new d(aVarA))));
        a.f.D(aVarA);
    }

    @Override // n0.a, n0.d4
    public void j3() {
        super.j3();
        V3();
    }
}
