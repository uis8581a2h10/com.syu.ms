package h0;

import android.util.Log;
import base.Configure;
import java.util.ArrayList;
import java.util.List;
import module.bt.CmdBtSG9832;
import o1.b0;
import o1.h0;
import o1.p0;
import o1.s0;
import o1.x;
import plugins.ZLink;
import util.log.LogType;

/* JADX INFO: loaded from: classes.dex */
public class g extends base.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static g f2542k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<String> f2543g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2544h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j0.b f2545i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2546j = false;

    public class a implements c.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.f f2547a = c.f.e();

        public a() {
        }

        @Override // c.d.a
        public boolean a(int i2) {
            this.f2547a.c(i2);
            return false;
        }

        @Override // c.d.a
        public boolean b(int i2) {
            this.f2547a.c(i2);
            return true;
        }
    }

    public class b implements c.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.f f2549a = c.f.e();

        public b() {
        }

        @Override // c.d.a
        public boolean a(int i2) {
            return false;
        }

        @Override // c.d.a
        public boolean b(int i2) {
            this.f2549a.c(i2);
            return true;
        }
    }

    public g() {
        P2("BT");
        this.f342f.n("Bt-TRAN");
        this.f342f.f16996d = Configure.Property.MODULE_DEBUG_PREFIX.c("bt", false);
        e3();
    }

    public static synchronized g Y2() {
        if (f2542k == null) {
            f2542k = new g();
        }
        return f2542k;
    }

    @Override // y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // base.b
    public void N2(int i2, int[] iArr, float[] fArr, String[] strArr) {
        Log.e("BT", "------- BT CMD = " + b0.c(i2, iArr, fArr, strArr) + " mRdaParser : " + this.f2545i);
        j0.b bVar = this.f2545i;
        if (bVar == null || !bVar.F(i2, iArr, fArr, strArr)) {
            if (i2 == 49) {
                if (s0.i(strArr, 0)) {
                    c.f2486b.o(strArr[0]);
                    return;
                }
                return;
            }
            if (i2 == 50) {
                c.f2486b.m();
                return;
            }
            if (i2 == 52) {
                e.b(strArr);
                return;
            }
            if (i2 == 53) {
                if (f3(strArr, 1)) {
                    a.f.p().t(LogType.CANBUS, "C_BT_NUMBER_NAME = " + strArr[0]);
                    e.a(strArr[0]);
                    return;
                }
                return;
            }
            if (i2 == 59) {
                if (s0.i(strArr, 0)) {
                    f fVar = c.f2486b;
                    if (fVar instanceof h0.b) {
                        ((h0.b) fVar).b0(strArr[0]);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i2 == 68) {
                if (s0.h(iArr, 0)) {
                    c.f2486b.J(iArr[0]);
                    return;
                }
                return;
            }
            if (i2 == 69) {
                if (s0.h(iArr, 0)) {
                    c.f2486b.q(iArr[0]);
                    return;
                }
                return;
            }
            switch (i2) {
                case 0:
                    c.f2486b.i();
                    break;
                case 1:
                    c.f2486b.V();
                    break;
                case 2:
                    c.f2486b.p();
                    break;
                case 3:
                    c.f2486b.E();
                    break;
                case 4:
                    c.f2486b.k();
                    break;
                case 5:
                    c.f2486b.l();
                    break;
                case 6:
                    if (b3(iArr, 1)) {
                        c.f2486b.h(iArr[0]);
                    }
                    break;
                case 7:
                    if (f3(strArr, 1)) {
                        c.f2486b.c(strArr[0]);
                    }
                    break;
                case 8:
                    c.f2486b.T();
                    break;
                case 9:
                    c.f2486b.n();
                    break;
                case 10:
                    c.f2486b.e();
                    break;
                case 11:
                    c.f2486b.z();
                    break;
                case 12:
                    if (f3(strArr, 1)) {
                        e.q(strArr[0]);
                    }
                    break;
                case 13:
                    if (b3(iArr, 1)) {
                        c.f2486b.P(iArr[0]);
                    }
                    break;
                case 14:
                    if (b3(iArr, 1)) {
                        c.f2486b.I(iArr[0]);
                    }
                    break;
                case 15:
                    if (b3(iArr, 1)) {
                        c.f2486b.C(iArr[0]);
                    }
                    break;
                case 16:
                    if (b3(iArr, 1)) {
                        e.A(iArr[0]);
                    }
                    break;
                case 17:
                    c.f2486b.reset();
                    break;
                case 18:
                    if (f3(strArr, 1)) {
                        c.f2486b.U(strArr[0]);
                    }
                    break;
                case 19:
                    if (f3(strArr, 1)) {
                        c.f2486b.g(strArr[0]);
                    }
                    break;
                case 20:
                    if (b3(iArr, 1)) {
                        c.f2486b.L(iArr[0]);
                    }
                    break;
                case 21:
                    if (f3(strArr, 1)) {
                        c.f2486b.D(strArr[0]);
                    }
                    break;
                case 22:
                    if (f3(strArr, 1)) {
                        c.f2486b.K(strArr[0]);
                    }
                    break;
                case 23:
                    if (f3(strArr, 1)) {
                        c.f2486b.A(strArr[0]);
                    }
                    break;
                case 24:
                    if (f3(strArr, 1)) {
                        c.f2486b.u(strArr[0]);
                    }
                    break;
                case 25:
                    if (f3(strArr, 1)) {
                        c.f2486b.N(strArr[0]);
                    }
                    break;
                case 26:
                    c.f2486b.j();
                    break;
                case 27:
                    c.f2486b.w();
                    break;
                case 28:
                    if (b3(iArr, 1)) {
                        e.f(iArr[0]);
                    }
                    break;
                case 29:
                    if (b3(iArr, 1)) {
                        c.f2486b.x(iArr[0]);
                    }
                    break;
                case 30:
                    if (b3(iArr, 1)) {
                        e.u(iArr[0]);
                    }
                    break;
                case 31:
                    if (b3(iArr, 1)) {
                        c.f2486b.H(iArr[0]);
                    }
                    break;
                case 32:
                    c.f2486b.S();
                    break;
                case 33:
                    c.f2486b.s();
                    break;
                case 34:
                    c.f2486b.G();
                    break;
                case 35:
                    c.f2486b.r();
                    break;
                case 36:
                    c.f2486b.d();
                    break;
                case 37:
                    c.f2486b.F();
                    break;
                case 38:
                    if (f3(strArr, 1)) {
                        c.f2486b.v(strArr[0]);
                    }
                    break;
                case 39:
                    c.f2486b.f();
                    break;
                case 40:
                    if (f3(strArr, 1)) {
                        c.f2486b.y(strArr[0]);
                    }
                    break;
                case 41:
                    c.f2486b.B();
                    break;
                case 42:
                    c.f2486b.M();
                    break;
                case 43:
                    c.f.e().c(576);
                    break;
                default:
                    switch (i2) {
                        case 55:
                            if (s0.h(iArr, 0)) {
                                X2(iArr[0] == 1);
                            }
                            break;
                        case 56:
                            c.f2486b.Q();
                            break;
                        case 57:
                            if (s0.i(strArr, 0)) {
                                c.f2486b.t(strArr[0]);
                            }
                            break;
                    }
                    break;
            }
        }
    }

    @Override // base.b
    public void O2(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (p0.h(strArr, 1)) {
                e.k(strArr[0]);
            }
            return;
        }
        if (i2 == 1) {
            if (p0.h(strArr, 1)) {
                e.j(strArr[0]);
                return;
            }
            return;
        }
        if (i2 == 2) {
            if (p0.b(iArr, 1)) {
                e.o(iArr[0]);
                return;
            }
            return;
        }
        if (i2 == 18) {
            if (p0.b(iArr, 1)) {
                e.B(iArr[0]);
                return;
            }
            return;
        }
        if (i2 == 19) {
            e.X(i2, iArr, fArr, strArr);
            return;
        }
        if (i2 == 22) {
            e.X(i2, iArr, fArr, strArr);
            return;
        }
        if (i2 == 24) {
            e.X(i2, iArr, null, strArr);
            return;
        }
        if (i2 == 26) {
            if (p0.h(strArr, 1)) {
                e.i(strArr[0]);
                return;
            }
            return;
        }
        if (i2 == 34) {
            if (p0.b(iArr, 1)) {
                e.c(iArr[0]);
                return;
            }
            return;
        }
        if (i2 == 28) {
            if (p0.b(iArr, 1)) {
                e.m(iArr[0]);
                return;
            }
            return;
        }
        if (i2 == 29) {
            if (p0.b(iArr, 1)) {
                e.L(iArr[0]);
                return;
            }
            return;
        }
        switch (i2) {
            case 5:
                e.X(i2, iArr, fArr, strArr);
                break;
            case 6:
                if (p0.h(strArr, 1)) {
                    e.N(strArr[0]);
                }
                break;
            case 7:
                if (p0.h(strArr, 1)) {
                    e.O(strArr[0]);
                }
                break;
            case 8:
                if (p0.h(strArr, 1)) {
                    e.q(strArr[0]);
                }
                break;
            case 9:
                if (p0.b(iArr, 1)) {
                    e.s(iArr[0]);
                    f fVar = c.f2486b;
                    if (fVar != null && (fVar instanceof CmdBtSG9832) && CmdBtSG9832.f13566v == 1) {
                        ((CmdBtSG9832) c.f2486b).k0();
                        break;
                    }
                }
                break;
            default:
                switch (i2) {
                    case 13:
                        if (p0.b(iArr, 1)) {
                            e.l(iArr[0]);
                        }
                        break;
                    case 14:
                        if (p0.h(strArr, 1)) {
                            e.E(strArr[0]);
                        }
                        break;
                    case 15:
                        if (p0.h(strArr, 1)) {
                            e.F(strArr[0]);
                        }
                        break;
                    case 16:
                        if (p0.h(strArr, 1)) {
                            e.S(strArr[0]);
                        }
                        break;
                }
                break;
        }
    }

    @Override // y.c
    public void P0(y.b bVar, int i2) {
        if (bVar == null) {
            return;
        }
        this.f342f.p(bVar, i2);
    }

    @Override // base.b
    public void Q2(h0 h0Var) {
    }

    public void X2(boolean z2) {
        if (c.f2494f != z2) {
            c.f2494f = z2;
            e.W(55, z2 ? 1 : 0);
            m1.c.e(214, z2 ? 1 : 0);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // base.b, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (bVar == null) {
        }
        super.Y1(bVar, i2, i3);
        this.f342f.m(bVar, i2);
        if (i3 == 0) {
            return;
        }
        j0.b bVar2 = this.f2545i;
        if (bVar2 == null || !bVar2.R(bVar, i2, i3)) {
            if (i2 == 0) {
                this.f342f.F(bVar, i2, c.f2506l);
                return;
            }
            if (i2 == 1) {
                this.f342f.F(bVar, i2, c.f2508m);
                return;
            }
            if (i2 == 2) {
                this.f342f.G(bVar, i2, c.I);
                return;
            }
            if (i2 == 3) {
                this.f342f.G(bVar, i2, c.J);
                return;
            }
            if (i2 == 4) {
                this.f342f.G(bVar, i2, c.K);
                return;
            }
            if (i2 == 20) {
                this.f342f.G(bVar, i2, c.A);
                return;
            }
            if (i2 == 23) {
                this.f342f.F(bVar, i2, c.f2520x);
                return;
            }
            if (i2 == 51) {
                this.f342f.F(bVar, i2, c.f2521y);
                return;
            }
            if (i2 == 55) {
                this.f342f.G(bVar, i2, c.f2494f ? 1 : 0);
                return;
            }
            if (i2 == 58) {
                x xVar = this.f342f;
                int[] iArr = new int[1];
                iArr[0] = c.W != 1 ? 0 : 1;
                xVar.G(bVar, i2, iArr);
                return;
            }
            if (i2 == 64) {
                this.f342f.G(bVar, i2, this.f2546j ? 1 : 0);
                return;
            }
            if (i2 == 68) {
                this.f342f.G(bVar, i2, c.D);
                return;
            }
            switch (i2) {
                case 6:
                    this.f342f.F(bVar, i2, c.f2512p);
                    break;
                case 7:
                    this.f342f.F(bVar, i2, c.f2513q);
                    break;
                case 8:
                    this.f342f.F(bVar, i2, c.f2498h);
                    break;
                case 9:
                    this.f342f.G(bVar, i2, c.E);
                    break;
                case 10:
                    this.f342f.G(bVar, i2, c.M);
                    break;
                case 11:
                    long j2 = c.f2493e0;
                    this.f342f.G(bVar, i2, (int) (j2 >> 32), (int) j2);
                    break;
                default:
                    switch (i2) {
                        case 13:
                            this.f342f.G(bVar, i2, c.N);
                            break;
                        case 14:
                            this.f342f.F(bVar, i2, c.f2514r);
                            break;
                        case 15:
                            this.f342f.F(bVar, i2, c.f2517u);
                            break;
                        case 16:
                            this.f342f.F(bVar, i2, c.f2518v);
                            break;
                        case 17:
                            this.f342f.F(bVar, i2, c.f2519w);
                            break;
                        case 18:
                            this.f342f.G(bVar, i2, c.f2522z);
                            break;
                        default:
                            switch (i2) {
                                case 26:
                                    this.f342f.F(bVar, i2, c.f2510n);
                                    break;
                                case 27:
                                    this.f342f.F(bVar, i2, c.f2511o);
                                    break;
                                case 28:
                                    this.f342f.G(bVar, i2, c.H);
                                    break;
                                case 29:
                                    this.f342f.G(bVar, i2, c.O);
                                    break;
                                default:
                                    switch (i2) {
                                        case 31:
                                            this.f342f.G(bVar, i2, c.Q);
                                            break;
                                        case 32:
                                            this.f342f.G(bVar, i2, c.S);
                                            break;
                                        case 33:
                                            this.f342f.G(bVar, i2, c.f2485a0);
                                            break;
                                        case 34:
                                            this.f342f.G(bVar, i2, c.T);
                                            break;
                                        default:
                                            switch (i2) {
                                                case 42:
                                                    this.f342f.G(bVar, i2, this.f2544h);
                                                    break;
                                                case 43:
                                                    if (!ZLink.Y().d0() && !h1.a.d().j()) {
                                                        this.f342f.G(bVar, i2, c.U);
                                                        break;
                                                    }
                                                    break;
                                                case 44:
                                                    this.f342f.F(bVar, i2, c.f2515s);
                                                    break;
                                                case 45:
                                                    this.f342f.G(bVar, i2, c.C);
                                                    break;
                                                case 46:
                                                    this.f342f.F(bVar, i2, c.f2516t);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
    }

    public synchronized j0.b Z2(z.e eVar) {
        j0.b bVar = this.f2545i;
        if (bVar == null || !eVar.equals(bVar.C())) {
            this.f2545i = new j0.b(eVar);
            d3(true);
        }
        return this.f2545i;
    }

    public j0.b a3() {
        return this.f2545i;
    }

    public final boolean b3(int[] iArr, int i2) {
        return iArr != null && iArr.length >= i2;
    }

    public void c3(int i2) {
        if (this.f2544h != i2) {
            this.f2544h = i2;
            e.W(42, i2);
        }
    }

    public final void d3(boolean z2) {
        if (z2 != this.f2546j) {
            this.f2546j = z2;
            e.W(64, z2 ? 1 : 0);
        }
    }

    public final void e3() {
        c.d dVarK = c.d.k();
        dVarK.l("A103000800", 24);
        dVarK.l("A103000400", 24);
        dVarK.l("A103001000", 25);
        dVarK.l("A103080000", 25);
        dVarK.l("A103000200", 87);
        dVarK.l("A103000100", 88);
        dVarK.l("A103004000", 85);
        dVarK.m("A103000000", "A103000800", "A103001000", "A103000200", "A103000100", "A103004000", "A103000400", "A103080000");
        dVarK.e(new a(), true, 24, 25);
        dVarK.f(new b(), 85, 87, 88);
    }

    public final boolean f3(String[] strArr, int i2) {
        return strArr != null && strArr.length >= i2;
    }
}
