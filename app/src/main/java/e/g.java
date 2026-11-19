package e;

import a.i;
import android.bluetooth.BluetoothClass;
import android.net.TrafficStats;
import android.util.Log;
import k0.tt;
import module.sound.AudioDevice;
import n0.k4;
import o1.j;
import o1.l;
import o1.n0;
import o1.o;
import o1.o0;
import o1.u;
import z.k;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Runnable f1685a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Runnable f1686b = new b();

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            u0.d.O1();
            if (g.e.g() == 2 && k4.f16508b == 53) {
                l.a().postDelayed(this, 250L);
            } else {
                l.a().postDelayed(this, 100L);
            }
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            u0.d.M1();
            if (g.e.g() == 2 && k4.f16508b == 53) {
                l.a().postDelayed(this, 250L);
            } else {
                l.a().postDelayed(this, 100L);
            }
        }
    }

    public static void A(int i2) {
        o oVar = c.f1640k;
        if (oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) {
            if (i2 == 0) {
                u0.d.M1();
                j.b(l.a(), f1686b, 500L);
            } else if (i2 == 1) {
                j.e(l.a(), f1686b);
            }
        }
    }

    public static void B(int i2) {
        o oVar = c.f1639j;
        if (oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) {
            if (i2 == 0) {
                u0.d.O1();
                j.b(l.a(), f1685a, 500L);
            } else if (i2 == 1) {
                j.e(l.a(), f1685a);
            }
        }
    }

    public static void C(int i2) {
        o oVar = c.A;
        if (oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) {
            c.M.c(260, i2);
        }
    }

    public static void D(int i2, int i3) {
        if (i3 == 1) {
            c.f.e().c(i2);
        }
    }

    public static void E(int i2, int i3) {
        int i4;
        Log.d("key", "keyCode = " + i2 + " action = " + i3);
        a.f.p().s("keyCode = " + i2 + " action = " + i3);
        if (m0.b.f13216e == 1) {
        }
        if (u0.b.f17342o != 1 || i2 == 243 || i2 == 228 || i2 == 227 || i2 == 220 || i3 != 0) {
            if (w0.d.J && w0.f.i() == 1 && i3 == 0) {
                return;
            }
            if (g.e.a() != 0 && g.e.a() != 1 && i3 == 0) {
                k.s(1, 0, 88);
                y0.e eVar = y0.f.f18029b;
                if (eVar instanceof AudioDevice) {
                    ((AudioDevice) eVar).z(false);
                }
            }
            if (i3 == 0 && i2 != 252) {
                if (u0.b.f17315f != 0 && u0.b.f17327j == 1 && (((i4 = u0.b.f17312e) == 1 && i2 != 220) || i4 == 0)) {
                    u0.d.N(0);
                }
                if (u0.b.f17329j1 == 1) {
                    u0.d.j3(0);
                }
            }
            o oVar = c.f1630a;
            if (oVar == null || !oVar.a(0, new int[]{i2, i3}, null, null, null) || i3 == 1) {
                if (u0.b.f17315f == 1 || i2 == 220 || i2 == 260 || i2 == 227 || i2 == 228) {
                    if (i3 == 1 && c.g.b().d(i2)) {
                        return;
                    }
                    switch (i2) {
                        case 220:
                            r(i3);
                            break;
                        case 221:
                            m(i3);
                            break;
                        case 222:
                            k(i3);
                            break;
                        case 223:
                            s(i3);
                            break;
                        case 224:
                            n(i3);
                            break;
                        case 225:
                            i(i3);
                            break;
                        case 226:
                            b(i3);
                            break;
                        case 227:
                            B(i3);
                            break;
                        case 228:
                            A(i3);
                            break;
                        case 229:
                            j(i3);
                            break;
                        case 230:
                            a(i3);
                            break;
                        case 231:
                            h(i3);
                            break;
                        case 232:
                            l(i3);
                            break;
                        case 233:
                            D(BluetoothClass.Device.PHONE_MODEM_OR_GATEWAY, i3);
                            break;
                        case 234:
                            f(i3);
                            break;
                        case 235:
                            u(i3);
                            break;
                        case 236:
                            q(i3);
                            break;
                        case 237:
                            e(i3);
                            break;
                        case 238:
                            p(i3);
                            break;
                        case 239:
                            x(i3);
                            break;
                        case 240:
                            w(i3);
                            break;
                        case i.a.Theme_actionModeShareDrawable /* 241 */:
                            c(i3);
                            break;
                        case i.a.Theme_actionModeFindDrawable /* 242 */:
                            g(i3);
                            break;
                        case i.a.Theme_actionModeWebSearchDrawable /* 243 */:
                            o(i3);
                            break;
                        case i.a.Theme_actionModePopupWindowStyle /* 244 */:
                        case i.a.Theme_preferenceFragmentStyle /* 245 */:
                        case i.a.Theme_preferencePanelStyle /* 246 */:
                        case i.a.Theme_preferenceHeaderPanelStyle /* 247 */:
                        case 248:
                        case 249:
                        case 250:
                            if (i3 == 1) {
                                u0.b.E0 = i2;
                                e.f1659b.c();
                                break;
                            }
                            break;
                        case 251:
                            t(i3);
                            break;
                        case 252:
                            d(i3);
                            break;
                        case i.a.Theme_dialogTitleDecorLayout /* 253 */:
                        case 254:
                        case 255:
                        case 256:
                        case 257:
                        case 258:
                        case 259:
                        case 260:
                        case 261:
                        case 262:
                        case 263:
                        case 264:
                        case 265:
                        case 266:
                        case 267:
                        case 268:
                        case i.a.Theme_findOnPageNextDrawable /* 269 */:
                        case i.a.Theme_findOnPagePreviousDrawable /* 270 */:
                        case 271:
                        case BluetoothClass.Device.COMPUTER_HANDHELD_PC_PDA /* 272 */:
                            v(i2 + TrafficStats.TAG_SYSTEM_BACKUP, i3);
                            break;
                    }
                }
            }
        }
    }

    public static void F(int i2, int i3) {
        switch (i2) {
            case 0:
                if (i3 == 0) {
                    u.i();
                }
                break;
            case 1:
                if (i3 == 0) {
                    u.v();
                }
                break;
            case 2:
                if (i3 == 0) {
                    if (h0.c.E != 4) {
                        h0.c.f2486b.e();
                    } else {
                        h0.c.f2486b.z();
                    }
                }
                break;
            case 3:
                D(577, i3);
                break;
            case 4:
                D(572, i3);
                break;
            case 5:
                D(545, i3);
                break;
            case 6:
                d(i3);
                break;
            case 7:
                C(i3);
                break;
            case 8:
                D(576, i3);
                break;
            case 9:
                D(5, i3);
                break;
        }
    }

    public static o G(int i2) {
        if (i2 == 0) {
            return c.B;
        }
        if (i2 == 1) {
            return c.C;
        }
        if (i2 == 2) {
            return c.D;
        }
        if (i2 == 3) {
            return c.E;
        }
        if (i2 == 4) {
            return c.F;
        }
        if (i2 != 5) {
            return null;
        }
        return c.G;
    }

    public static void a(int i2) {
        o oVar = c.f1643n;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            u.h();
        }
    }

    public static void b(int i2) {
        o oVar = c.f1638i;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            u0.d.u1();
        }
    }

    public static void c(int i2) {
        if (i2 == 0) {
            if (u.n0()) {
                w0.d.f17785b.x(-1);
            } else {
                u.x0();
            }
        }
    }

    public static void d(int i2) {
        o oVar = c.f1654y;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            if (u0.b.f17327j == 0) {
                u0.d.N(1);
            } else {
                u0.d.N(0);
            }
        }
    }

    public static void e(int i2) {
        o oVar = c.f1648s;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            int i3 = p0.b.f17019f;
            if (i3 == 1) {
                u.H();
            } else if (i3 == 2) {
                u.d();
            }
        }
    }

    public static void f(int i2) {
        o oVar = c.f1647r;
        if ((oVar == null || !oVar.a(i2, null, null, null, null)) && i2 == 0) {
            int[] iArr = u0.b.f17361w == 0 ? u0.b.Y2 : u0.b.Z2;
            int length = iArr.length;
            u0.d.V(o0.a(iArr[((n0.c(iArr, u0.b.K) + length) - 1) % length], 0, u0.b.Q));
        }
    }

    public static void g(int i2) {
        o oVar = c.f1653x;
        if (oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) {
            c.K.c(i.a.Theme_actionModeFindDrawable, i2);
        }
    }

    public static void h(int i2) {
        o oVar = c.f1644o;
        if (oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) {
            c.J.c(231, i2);
        }
    }

    public static void i(int i2) {
        o oVar = c.f1637h;
        if (oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) {
            c.I.c(225, i2);
        }
    }

    public static void j(int i2) {
        o oVar = c.f1642m;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            u0.d.C1();
        }
    }

    public static void k(int i2) {
        o oVar = c.f1634e;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            c.f.e().c(BluetoothClass.Device.PHONE_ISDN);
        }
    }

    public static void l(int i2) {
        o oVar = c.f1645p;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            u0.d.N1();
        }
    }

    public static void m(int i2) {
        o oVar = c.f1633d;
        if (oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) {
            c.L.c(221, i2);
        }
    }

    public static void n(int i2) {
        o oVar = c.f1636g;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            c.f.e().c(87);
        }
    }

    public static void o(int i2) {
        o oVar = c.f1652w;
        if (oVar == null || !oVar.a(i2, null, null, null, null)) {
            tt.a3().Y2(1003, new int[]{i2 == 0 ? 1 : 0}, null, null);
        }
    }

    public static void p(int i2) {
        o oVar = c.f1649t;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            u0.d.w1();
        }
    }

    public static void q(int i2) {
        o oVar = c.f1631b;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            c.f.e().c(85);
        }
    }

    public static void r(int i2) {
        o oVar = c.f1632c;
        if (oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) {
            c.H.c(220, i2);
        }
    }

    public static void s(int i2) {
        o oVar = c.f1635f;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            c.f.e().c(88);
        }
    }

    public static void t(int i2) {
        o oVar = c.f1655z;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            if (u.n0()) {
                w0.d.f17785b.x(-1);
            } else {
                u.x0();
            }
        }
    }

    public static void u(int i2) {
        o oVar = c.f1641l;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            u.z0();
        }
    }

    public static void v(int i2, int i3) {
        o oVarG = G(i2);
        if (oVarG == null || !oVarG.a(i3, null, null, null, null) || i3 == 1) {
            a1.b.f116b.k(i2, i3);
        }
    }

    public static void w(int i2) {
        o oVar = c.f1651v;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            int i3 = u0.b.D;
            if (i3 == 1) {
                int i4 = w0.d.U;
                if (i4 == 1) {
                    w0.d.f17785b.g();
                    return;
                } else {
                    if (i4 != 4) {
                        return;
                    }
                    w0.d.f17785b.d();
                    return;
                }
            }
            if (i3 == 6) {
                d1.d.f1604b.g();
                return;
            }
            if (i3 == 3) {
                h0.c.f2486b.i();
            } else {
                if (i3 == 4) {
                    o0.e.f16761b.i();
                    return;
                }
                switch (i3) {
                    case 8:
                    case 9:
                    case 10:
                        i.N(i3);
                        break;
                }
            }
        }
    }

    public static void x(int i2) {
        o oVar = c.f1650u;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            int i3 = u0.b.D;
            if (i3 == 1) {
                int i4 = w0.d.T;
                if (i4 == 0) {
                    w0.d.f17785b.c();
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    w0.d.f17785b.i();
                    return;
                }
            }
            if (i3 == 6) {
                d1.d.f1604b.c();
                return;
            }
            if (i3 == 3) {
                h0.c.f2486b.V();
            } else {
                if (i3 == 4) {
                    o0.e.f16761b.j();
                    return;
                }
                switch (i3) {
                    case 8:
                    case 9:
                    case 10:
                        i.J(i3);
                        break;
                }
            }
        }
    }

    public static void y(int i2) {
        o oVar = c.f1646q;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            c.f.e().c(BluetoothClass.Device.PHONE_MODEM_OR_GATEWAY);
        }
    }

    public static void z(int i2) {
        o oVar = c.f1646q;
        if ((oVar == null || !oVar.a(i2, null, null, null, null) || i2 == 1) && i2 == 0) {
            u.b1();
        }
    }
}
