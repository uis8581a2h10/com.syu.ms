package n0;

import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class c3 extends n0.a {

    public class a implements c.g.a {
        public a() {
        }

        @Override // c.g.a
        public boolean a() {
            if (o1.u.k0(App.c(), "vn.gotech.voice")) {
                o1.u.J0("vn.gotech.voice");
                return true;
            }
            if (!o1.u.k0(App.c(), "ai.zalo.kiki.car")) {
                return false;
            }
            o1.u.J0("ai.zalo.kiki.car");
            return true;
        }
    }

    @Override // n0.a, n0.d4
    public void L3() {
        k4.f16509c = "YIN";
        m1.a.f13559d = 278;
    }

    @Override // n0.d4
    public boolean S3(String str) {
        boolean z2 = (!m3() || "NOR".equals(k4.f16509c) || "BUG".equals(k4.f16509c) || str.contains("XYZ") || str.contains(k4.f16509c)) ? false : true;
        if (!z2) {
            z.k.s(1, 0, 52);
        }
        return z2;
    }

    @Override // n0.d4
    public void x3() throws Throwable {
        super.x3();
        c.g.b().h(7, new a());
    }
}
