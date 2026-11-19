package e;

import android.bluetooth.BluetoothClass;
import android.net.dhcp.DhcpPacket;
import o1.o;
import o1.u;
import o1.v;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static o f1617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static o f1618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static o f1619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static o f1620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static o f1621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static o f1622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static o f1623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static o f1624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static o f1625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static o f1626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static o f1627k;

    /* JADX INFO: renamed from: e.a$a, reason: collision with other inner class name */
    public class C0036a implements o {
        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != 0) {
                return false;
            }
            u.U0();
            return false;
        }
    }

    public class b implements o {
        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != 0) {
                return false;
            }
            u0.d.A1();
            return false;
        }
    }

    public class c implements o {
        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != 0) {
                return false;
            }
            o0.e.f16761b.f();
            return false;
        }
    }

    public class d implements o {
        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != 0) {
                return false;
            }
            if (u.b0()) {
                u.k();
                return false;
            }
            u.E();
            return false;
        }
    }

    public class e implements o {
        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != 0) {
                return false;
            }
            z.k.s(1, 1, 34);
            return false;
        }
    }

    public class f implements o {
        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != 0) {
                return false;
            }
            c.f.e().c(BluetoothClass.Device.PHONE_ISDN);
            return false;
        }
    }

    public class g implements o {
        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (iArr == null || iArr.length < 2 || iArr[1] != 0) {
                return false;
            }
            if (iArr[0] == 220) {
                if (u0.b.q4 != 0 && u0.b.f17301a0 == 0) {
                    u0.d.U1(0);
                    z.k.s(1, 170, 145);
                } else {
                    if (u0.b.f17315f != 0) {
                        return false;
                    }
                    u0.d.U1(1);
                }
            } else {
                if (u0.b.f17315f != 0 || u0.b.f17363x == 0) {
                    return false;
                }
                u0.d.U1(1);
            }
            return true;
        }
    }

    public class h implements o {
        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != 0) {
                return false;
            }
            u0.d.N1();
            return false;
        }
    }

    public class i implements o {
        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (u0.b.f17342o == 1 || i2 != 0) {
                return false;
            }
            u0.d.U1(2);
            return false;
        }
    }

    public class j implements o {
        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != 0) {
                return false;
            }
            u0.d.u3(2);
            return false;
        }
    }

    public class k implements o {
        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 == 0) {
                if (u0.b.f17327j != 0) {
                    u0.d.N(0);
                } else if (u0.b.f17321h != 0) {
                    u0.d.u3(0);
                } else {
                    u0.d.C3(1);
                }
            }
            return false;
        }
    }

    public static o a() {
        if (f1617a == null) {
            f1617a = new g();
        }
        return f1617a;
    }

    public static o b() {
        if (f1626j == null) {
            f1626j = new e();
        }
        return f1626j;
    }

    public static o c() {
        if (f1624h == null) {
            f1624h = new c();
        }
        return f1624h;
    }

    public static void d() {
        e.c.f1630a = a();
        v vVar = e.c.H;
        vVar.b();
        vVar.a(h(), -500);
        vVar.a(f(), 2000);
        v vVar2 = e.c.I;
        vVar2.b();
        vVar2.a(e(), -500);
        v vVar3 = e.c.J;
        vVar3.b();
        vVar3.a(c(), -500);
        vVar3.a(b(), DhcpPacket.MAX_LENGTH);
        v vVar4 = e.c.K;
        vVar4.b();
        vVar4.a(l(), -500);
        vVar4.a(b(), DhcpPacket.MAX_LENGTH);
        v vVar5 = e.c.L;
        vVar5.b();
        vVar5.a(i(), -500);
        v vVar6 = e.c.M;
        vVar6.b();
        vVar6.a(e(), -500);
        vVar6.a(f(), 2000);
    }

    public static o e() {
        if (f1623g == null) {
            f1623g = new b();
        }
        return f1623g;
    }

    public static o f() {
        if (f1619c == null) {
            f1619c = new i();
        }
        return f1619c;
    }

    public static o g() {
        if (f1627k == null) {
            f1627k = new f();
        }
        return f1627k;
    }

    public static o h() {
        if (f1618b == null) {
            f1618b = new h();
        }
        return f1618b;
    }

    public static o i() {
        if (f1622f == null) {
            f1622f = new C0036a();
        }
        return f1622f;
    }

    public static o j() {
        if (f1620d == null) {
            f1620d = new j();
        }
        return f1620d;
    }

    public static o k() {
        if (f1621e == null) {
            f1621e = new k();
        }
        return f1621e;
    }

    public static o l() {
        if (f1625i == null) {
            f1625i = new d();
        }
        return f1625i;
    }
}
