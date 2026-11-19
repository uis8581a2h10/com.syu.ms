package i1;

import android.util.Log;
import java.util.Arrays;
import k0.st;
import o1.h0;
import o1.s0;

/* JADX INFO: loaded from: classes2.dex */
public class z extends i1.a<d> {
    public final Runnable A;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2927k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2928l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2929m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f2930n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f2931o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2932p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2933q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2934r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2935s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2936t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public h0 f2937u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2938v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2939w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2940x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f2941y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Runnable f2942z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z zVar = z.this;
            zVar.z(zVar.f2938v, zVar.f2939w, zVar.f2940x);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2944a = false;

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            boolean z2;
            boolean z3 = u0.b.f17301a0 == 1 && u0.b.f17315f == 1;
            if (z3 != this.f2944a) {
                this.f2944a = z3;
                if (z3) {
                    st.A(z.this.f2941y);
                } else {
                    st.r0(z.this.f2941y);
                }
            }
            int i3 = z.this.f2938v;
            Log.e("Device", "DataMain.sHostBackcar: " + u0.b.f17342o + " DataMain.sHandbrake : " + u0.b.f17330k);
            if (u0.b.f17342o == 1) {
                i2 = 32;
                z2 = true;
            } else {
                i2 = u0.b.f17330k == 1 ? 16 : 64;
                z2 = false;
            }
            z zVar = z.this;
            if (zVar.f2938v != i2) {
                zVar.f2938v = i2;
                Log.e("Device", "DataMain.sHostBackcar: " + u0.b.f17342o + " DataMain.sHandbrake : " + u0.b.f17330k + " rearRadarOn: " + z2);
                z zVar2 = z.this;
                int i4 = zVar2.f2940x;
                int i5 = z2 ? i4 | 2 : i4 & (-3);
                zVar2.f2940x = i5;
                zVar2.z(zVar2.f2938v, zVar2.f2939w, i5);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.a2;
            z zVar = z.this;
            if (i2 != zVar.f2939w) {
                zVar.f2939w = Math.max(0, Math.min(i2, 255));
            }
        }
    }

    public class d extends e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int[] f2947h = {46};

        public d() {
        }

        @Override // i1.e
        public boolean a(int i2) {
            int iIntValue = (this.f2685e.intValue() & 255) + (this.f2684d.intValue() & 255);
            for (int i3 = 0; i3 < this.f2684d.intValue(); i3++) {
                iIntValue += this.f2683c[i3] & 255;
            }
            return (iIntValue ^ 255) == (i2 & 255);
        }

        @Override // i1.e
        public boolean c(int i2) {
            if (this.f2684d == null) {
                this.f2684d = Integer.valueOf(i2 & 255);
            }
            return this.f2684d != null;
        }

        @Override // i1.e
        public int[] f() {
            return this.f2947h;
        }

        @Override // i1.e
        public boolean j() {
            return true;
        }
    }

    public z(int i2, int i3) {
        super(i2, i3);
        this.f2927k = "PluginZhiHangRadar";
        this.f2928l = true;
        this.f2929m = 1;
        this.f2930n = 2;
        this.f2931o = 4;
        this.f2932p = 8;
        this.f2933q = 0;
        this.f2934r = 0;
        this.f2935s = 0;
        this.f2936t = 0;
        this.f2937u = new h0("zh_radar");
        this.f2938v = 0;
        this.f2939w = 0;
        this.f2940x = 0;
        this.f2941y = new a();
        b bVar = new b();
        this.f2942z = bVar;
        c cVar = new c();
        this.A = cVar;
        d dVar = new d();
        this.f2786a = dVar;
        dVar.h();
        v();
        int iH = this.f2937u.h(0, 15);
        this.f2940x = iH;
        this.f2933q = (iH & 1) > 0 ? 1 : 0;
        this.f2934r = (iH & 2) > 0 ? 1 : 0;
        this.f2935s = (iH & 4) > 0 ? 1 : 0;
        this.f2936t = (8 & iH) > 0 ? 1 : 0;
        u0.c.B.a(bVar, 0);
        u0.c.f17374f.a(bVar, 0);
        u0.c.f17371c.a(bVar, 0);
        u0.c.f17381m.a(bVar, 1);
        o1.h.f16861b.a(cVar, 1);
    }

    public synchronized void A(int i2, boolean z2) {
        int i3 = this.f2940x;
        int i4 = i3 & 15;
        int i5 = z2 ? i2 | i3 : (~i2) & i3;
        if (i4 != i5) {
            this.f2940x = i5;
            this.f2937u.q(0, i5);
            this.f2937u.e(0);
            z(this.f2938v, this.f2939w, this.f2940x);
        }
    }

    @Override // i1.s
    public boolean j(int i2, int[] iArr, float[] fArr, String[] strArr) {
        Log.e("Device", "PluginZhiHangRadar handleCmd : " + i2 + " ints : " + Arrays.toString(iArr));
        if (i2 != 0) {
            return false;
        }
        if (s0.h(iArr, 0)) {
            int i3 = iArr[0];
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 == 4 && s0.h(iArr, 1)) {
                                int i4 = iArr[1] == 1 ? 1 : 0;
                                if (this.f2936t != i4) {
                                    this.f2936t = i4;
                                    r(i2, 0, this.f2933q, this.f2935s, this.f2934r, i4);
                                    A(8, i4 == 1);
                                }
                            }
                        } else if (s0.h(iArr, 1)) {
                            int i5 = iArr[1] == 1 ? 1 : 0;
                            if (this.f2934r != i5) {
                                this.f2934r = i5;
                                r(i2, 0, this.f2933q, this.f2935s, i5, this.f2936t);
                                A(2, i5 == 1);
                            }
                        }
                    } else if (s0.h(iArr, 1)) {
                        int i6 = iArr[1] == 1 ? 1 : 0;
                        if (this.f2935s != i6) {
                            this.f2935s = i6;
                            A(4, i6 == 1);
                            r(i2, 0, this.f2933q, this.f2935s, this.f2934r, this.f2936t);
                        }
                    }
                } else if (s0.h(iArr, 1)) {
                    int i7 = iArr[1] == 1 ? 1 : 0;
                    if (this.f2933q != i7) {
                        this.f2933q = i7;
                        A(1, i7 == 1);
                        r(i2, 0, this.f2933q, this.f2935s, this.f2934r, this.f2936t);
                    }
                }
            } else if (s0.h(iArr, 4)) {
                int i8 = iArr[1];
                this.f2933q = i8;
                int i9 = iArr[2];
                this.f2935s = i9;
                int i10 = iArr[3];
                this.f2934r = i10;
                int i11 = iArr[4];
                this.f2936t = i11;
                int i12 = ((i11 << 3) | i8 | (i10 << 1) | (i9 << 2)) & 15;
                if (this.f2940x != i12) {
                    this.f2940x = i12;
                    this.f2937u.q(0, i12);
                    this.f2937u.e(0);
                    z(this.f2938v, this.f2939w, i12);
                    r(i2, 0, this.f2933q, this.f2935s, this.f2934r, this.f2936t);
                }
            }
        }
        return true;
    }

    @Override // i1.s
    public void l(int[] iArr) {
        Log.e("Device", "PluginZhiHangRadar onHandle DATA : " + o1.b0.e(iArr, 0, iArr.length));
        if (((d) this.f2786a).f2684d.intValue() == 4) {
            int i2 = iArr[0] & 255;
            if (i2 == 34) {
                y(iArr[1], iArr[2], iArr[3], iArr[4], false, true);
                return;
            }
            if (i2 != 35) {
                return;
            }
            int i3 = iArr[1] & 255;
            int i4 = iArr[2] & 255;
            int i5 = iArr[3] & 255;
            int i6 = iArr[4] & 255;
            if (u0.b.f17342o == 0) {
                if (l0.c0.f13057g != i3 || l0.c0.f13058h != i4 || l0.c0.f13059i != i5 || l0.c0.f13060j != i6) {
                    if (i3 != 0 || i4 != 0 || i5 != 0 || i6 != 0) {
                        u0.d.C2(1);
                    } else if (u0.b.f17345p == 1) {
                        l0.c0.f13061k = 2;
                        l0.b0.b(l0.c0.f13062l);
                    }
                }
                l0.c0.f13057g = i3;
                l0.c0.f13058h = i4;
                l0.c0.f13059i = i5;
                l0.c0.f13060j = i6;
            }
            y(iArr[1], iArr[2], iArr[3], iArr[4], true, true);
        }
    }

    @Override // i1.s
    public void o(byte[] bArr) {
    }

    @Override // i1.s
    public boolean p(y.b bVar, int i2, int i3) {
        if (i3 == 1) {
            if (i2 != 0) {
                return false;
            }
            t(bVar, i2, 0, this.f2933q, this.f2935s, this.f2934r, this.f2936t);
        }
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void x(int i2, int i3) {
        int i4 = i3 & 255;
        int i5 = (i4 <= 0 || i4 > 10) ? 10 : i4 - 1;
        if (i5 < 0) {
            return;
        }
        if (u0.b.G != 0 || st.l0()) {
            u0.d.I3(i2, i5);
            u0.c.R.c(new int[]{i2, i5});
        } else {
            u0.d.I3(i2, 10);
            u0.c.R.c(new int[]{i2, 10});
        }
    }

    public final void y(int i2, int i3, int i4, int i5, boolean z2, boolean z3) {
        int i6 = z2 ? 16 : 20;
        if (!z3) {
            i4 = 0;
        }
        x(i6, i4);
        int i7 = z2 ? 15 : 19;
        if (!z3) {
            i3 = 0;
        }
        x(i7, i3);
        int i8 = z2 ? 17 : 21;
        if (!z3) {
            i5 = 0;
        }
        x(i8, i5);
        int i9 = z2 ? 14 : 18;
        if (!z3) {
            i2 = 0;
        }
        x(i9, i2);
    }

    public void z(int... iArr) {
        if (iArr.length != 3) {
            return;
        }
        int[] iArr2 = new int[6];
        iArr2[0] = 85;
        int i2 = 0;
        int i3 = 0;
        while (i2 < iArr.length) {
            int i4 = i2 + 1;
            iArr2[i4] = iArr[i2];
            i3 += iArr[i2] & 255;
            i2 = i4;
        }
        iArr2[4] = i3 & 255;
        iArr2[5] = 255;
        if (this.f2609h != null) {
            Log.e("Device", "PluginZhiHangRadar Write DATA : " + o1.b0.e(iArr2, 0, 6));
            this.f2609h.f(iArr2);
        }
    }
}
