package f1;

import android.net.ProxyProperties;
import android.net.wifi.WifiEnterpriseConfig;
import android.os.Handler;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import base.Configure;
import java.util.HashMap;
import java.util.LinkedHashMap;
import o1.s0;
import o1.x;

/* JADX INFO: loaded from: classes2.dex */
public class o {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static HashMap<f, d> f2147l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static o f2148m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SparseArray<String> f2151c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2149a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f2150b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SparseArray<a> f2152d = new SparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SparseArray<String> f2153e = new SparseArray<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseIntArray f2154f = new SparseIntArray();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashMap<String, p1.a> f2155g = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2156h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2157i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SparseIntArray f2158j = new SparseIntArray();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2159k = false;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public q f2160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2161b = 0;

        public a(q qVar) {
            this.f2160a = qVar;
        }

        public boolean a(q qVar) {
            q qVar2 = this.f2160a;
            return qVar2 == null || qVar == null || !qVar2.equals(qVar);
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2164b;

        public b(int i2, int i3) {
            this.f2163a = i2;
            this.f2164b = i3;
        }

        public int a() {
            return this.f2163a;
        }

        public int b() {
            return this.f2164b;
        }

        public String toString() {
            return "ChipInfo: [id : " + this.f2163a + "  type: " + this.f2164b + "]";
        }
    }

    public interface c {
        void x0(q qVar);
    }

    public interface e {
        void c(boolean z2, b[] bVarArr);

        d d(int i2, String str);
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f2171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2172b;

        public f(String str, int i2) {
            this.f2171a = str;
            this.f2172b = i2;
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof f)) {
                return super.equals(obj);
            }
            f fVar = (f) obj;
            return s0.j(this.f2171a, fVar.f2171a) && this.f2172b == fVar.f2172b;
        }

        public int hashCode() {
            return !s0.t(this.f2171a) ? (this.f2171a.hashCode() * 31) + this.f2172b : super.hashCode();
        }

        public String toString() {
            return "Video : [" + this.f2171a + " " + this.f2172b + "]";
        }
    }

    static {
        HashMap<f, d> map = new HashMap<>();
        f2147l = map;
        map.put(new f("TP2850", 1), new d("/dev/i2c-1", 68, f1.b.class));
        f2147l.put(new f("TP2850", 2), new d("/dev/i2c-0", 68, f1.b.class));
        f2147l.put(new f("TP2860", 2), new d("/dev/i2c-0", 68, f1.d.class));
        f2147l.put(new f("TP2815", 2), new d("/dev/i2c-0", 68, f1.a.class));
        f2147l.put(new f("TP2854", 2), new d("/dev/i2c-0", 68, f1.c.class));
        f2147l.put(new f("IT8641", 0), new d("/dev/i2c-0", 56, k.class));
        String strH = Configure.Property.CUSTOMER_PLATFORM_P.h(ProxyProperties.LOCAL_EXCL_LIST);
        if (strH.isEmpty()) {
            strH = Configure.Property.CUSTOMER_PLATFORM.h(ProxyProperties.LOCAL_EXCL_LIST);
        }
        if (strH.equals("HDMI-RV")) {
            f2147l.put(new f("LT6911", 0), new d("/dev/i2c-0", 56, i.class));
        } else {
            f2147l.put(new f("LT6911", 0), new d("/dev/i2c-0", 43, i.class));
        }
        if (strH.equals("8918L")) {
            f2147l.put(new f("LT8918", 0), new d("/dev/i2c-0", 33, m.class));
            f2147l.put(new f("LT8918", 1), new d("/dev/i2c-0", 33, m.class));
        } else {
            boolean zB = Configure.Property.CHIP8918_COMP_ADAPTIVE.b(false);
            f2147l.put(new f("LT8918", 0), new d("/dev/i2c-0", 33, zB ? n.class : l.class));
            f2147l.put(new f("LT8918", 1), new d("/dev/i2c-0", 33, zB ? n.class : l.class));
        }
        f2147l.put(new f("TC3587", 0), new d("/dev/i2c-0", 15, g.class));
        f2148m = null;
    }

    public o() {
        this.f2151c = null;
        this.f2151c = new SparseArray<>();
        String strO = s0.o("sys.fyt.back_0_video_ic", ProxyProperties.LOCAL_EXCL_LIST);
        Log.e("DeviceManager", "========================>> back_0_video_ic  = " + strO);
        if (!s0.t(strO) && !strO.contains(WifiEnterpriseConfig.EMPTY_VALUE) && this.f2153e.indexOfValue(strO) < 0) {
            this.f2153e.put(0, strO);
        }
        String strO2 = s0.o("sys.fyt.front_video_ic", ProxyProperties.LOCAL_EXCL_LIST);
        Log.e("DeviceManager", "========================>> front_video_ic  = " + strO2);
        if (!s0.t(strO2) && !strO2.contains(WifiEnterpriseConfig.EMPTY_VALUE) && this.f2153e.indexOfValue(strO2) < 0) {
            this.f2153e.put(1, strO2);
        }
        String strO3 = s0.o("sys.fyt.back_video_ic", ProxyProperties.LOCAL_EXCL_LIST);
        Log.e("DeviceManager", "========================>> back_video_ic  = " + strO3);
        if (!s0.t(strO3) && !strO3.contains(WifiEnterpriseConfig.EMPTY_VALUE) && this.f2153e.indexOfValue(strO3) < 0) {
            this.f2153e.put(2, strO3);
        }
        String strO4 = s0.o("ro.fyt.main_video_ic", ProxyProperties.LOCAL_EXCL_LIST);
        Log.e("DeviceManager", "========================>> main_video_ic  = " + strO4);
        if (!s0.t(strO4) && !strO4.contains(WifiEnterpriseConfig.EMPTY_VALUE) && this.f2153e.indexOfValue(strO4) < 0) {
            this.f2153e.put(0, strO4);
        }
        String strO5 = s0.o("ro.fyt.sub_video_ic", ProxyProperties.LOCAL_EXCL_LIST);
        Log.e("DeviceManager", "========================>> sub_video_ic  = " + strO5);
        if (s0.t(strO5) || strO5.contains(WifiEnterpriseConfig.EMPTY_VALUE) || this.f2153e.indexOfValue(strO5) >= 0) {
            return;
        }
        this.f2153e.put(1, strO5);
    }

    public static void a(f fVar, d dVar) {
        f2147l.put(fVar, dVar);
    }

    public static o g() {
        if (f2148m == null) {
            f2148m = new o();
        }
        return f2148m;
    }

    public static d i(int i2, String str) {
        f fVar = new f(str, i2);
        d dVar = f2147l.get(fVar);
        Log.e("DeviceManager", fVar + " -- " + dVar);
        return dVar;
    }

    public void A(int i2, String str) {
        this.f2151c.put(i2, str);
    }

    public boolean B(int i2) {
        return C(i2, 1);
    }

    public boolean C(int i2, int i3) {
        boolean z2 = this.f2159k;
        if (!z2) {
            return z2;
        }
        int size = this.f2152d.size();
        if (this.f2156h != i2) {
            this.f2156h = i2;
            w(i3, i2);
        }
        if (size <= 0) {
            return this.f2159k;
        }
        for (int i4 = 0; i4 < size; i4++) {
            int iKeyAt = this.f2152d.keyAt(i4);
            q qVarD = d(iKeyAt);
            if (qVarD != null) {
                boolean z3 = iKeyAt == i2;
                qVarD.D = z3;
                if (z3) {
                    Log.e("DeviceManager", "========================>> isSupportReversing = " + qVarD.D + " Camera Id: " + i2);
                    qVarD.K(i3);
                    qVarD.j(i3);
                    this.f2157i = i3;
                }
            }
        }
        return this.f2159k;
    }

    public void D(int i2, int i3) {
        q qVarD = d(i2);
        if (qVarD != null) {
            qVarD.O(i3);
        }
    }

    public void E(int i2, int i3) {
        q qVarD = d(i2);
        if (qVarD != null) {
            qVarD.P(i3);
        }
    }

    public void F(int i2, int i3) {
        int iC;
        int i4;
        if (this.f2159k && (iC = c(i2)) != -1 && this.f2154f.get(i2, -1) == iC) {
            q qVarD = d(iC);
            if (qVarD instanceof s) {
                if (qVarD.t()) {
                    ((s) qVarD).c0(i2, i3);
                    return;
                } else {
                    ((s) qVarD).b0(i2, i3);
                    return;
                }
            }
            int iO = o(iC);
            if (i3 != 0 || iO == i2) {
                this.f2158j.append(iC, i3);
                int iO2 = o(iC);
                if (qVarD == null || !qVarD.t()) {
                    return;
                }
                Log.e("DeviceManager", "======>> syncVideoId(int what, int channel) ==>> fixCamera camera index : " + iC + " toId: " + iO2 + " dev.imagType: " + qVarD.f2181i);
                if (iO2 <= 0 || (i4 = qVarD.f2181i) != iO2) {
                    f(iC, iO2);
                } else {
                    qVarD.T(i4, 1);
                }
            }
        }
    }

    public void G(int i2, int i3, int i4) {
        Log.e("DeviceManager", "========================>>000 videoChannel videoId: " + i3 + " what: " + i4);
        q qVarD = d(i2);
        Log.e("DeviceManager", "========================>>001 videoChannel videoId: " + i3 + " what: " + i4 + " dev: " + qVarD);
        if (qVarD != null) {
            int iE = i3 == this.f2157i ? qVarD.E() : i3;
            if (i3 == this.f2157i && i3 == i4) {
                i4 = 1;
            }
            qVarD.T(iE, i4);
        }
    }

    public void b(int i2, String str, d dVar) {
        Log.e("DeviceManager", "==>> addImageChip() index = " + i2 + " type: " + str + " i2cDevPath : " + dVar.f2166a + " Dev Class:" + dVar.f2169d + " I2c Class: " + dVar.f2170e);
        q qVar = null;
        p1.a aVar = s0.t(dVar.f2166a) ? null : this.f2155g.get(dVar.f2166a);
        if (aVar == null && !s0.t(dVar.f2166a)) {
            aVar = (p1.a) new j1.a(dVar.f2170e).b();
            aVar.b(dVar.f2166a);
            this.f2155g.put(dVar.f2166a, aVar);
        }
        Class<? extends q> cls = dVar.f2169d;
        if (cls != null) {
            if (aVar != null) {
                j1.a aVar2 = new j1.a(cls);
                Class<?> cls2 = Integer.TYPE;
                qVar = (q) aVar2.c(cls2, p1.a.class, cls2, Handler.class).d(Integer.valueOf(i2), aVar, Integer.valueOf(dVar.f2167b), dVar.f2168c).b();
            } else {
                qVar = (q) new j1.a(cls).c(Integer.TYPE, Handler.class).d(Integer.valueOf(i2), dVar.f2168c).b();
            }
        }
        if (qVar != null) {
            z(i2, qVar);
        }
    }

    public int c(int i2) {
        return this.f2154f.get(i2, -1);
    }

    public q d(int i2) {
        a aVar = this.f2152d.get(i2, null);
        if (aVar != null) {
            return aVar.f2160a;
        }
        return null;
    }

    public q e(int i2) {
        for (int i3 = 0; i3 < this.f2152d.size(); i3++) {
            q qVar = this.f2152d.valueAt(i3).f2160a;
            if (qVar != null && qVar.G == i2) {
                return qVar;
            }
        }
        return null;
    }

    public boolean f(int i2, int i3) {
        Log.e("DeviceManager", "========================>> fixCamera(int index, int channel) index = " + i2 + " channel: " + i3);
        boolean z2 = this.f2159k;
        if (!z2) {
            return z2;
        }
        int iKeyAt = this.f2152d.size() == 1 ? this.f2152d.keyAt(0) : i2;
        boolean z3 = iKeyAt == this.f2156h;
        boolean z4 = u0.b.f17342o != 0;
        if (z3 && z4) {
            i3 = this.f2157i;
        } else if (i3 == 0 || u0.b.q4 == 0) {
            i3 = 0;
        }
        int i4 = this.f2157i;
        if (i3 == i4) {
            G(iKeyAt, i3, i4);
        }
        q qVarD = d(iKeyAt);
        if (qVarD == null) {
            return this.f2159k;
        }
        boolean z5 = z3 && qVarD.u();
        Log.e("DeviceManager", "========================>>000 fixCamera videoId: " + i3 + "   index: " + i2 + " reversing: " + z5);
        if (i3 != 0) {
            Log.e("DeviceManager", "========================>>000 fixCamera videoId: " + qVarD.f2181i + " dev readyToReversing: " + qVarD.f2196x + " isSupportReversing:" + qVarD.D);
            if (qVarD.f2181i != 0 && !qVarD.u()) {
                qVarD.R();
                qVarD.a();
                a.i.a0(20L);
            }
            if ((z5 && i3 == this.f2157i) || (!z5 && i3 != this.f2157i)) {
                if (i3 == this.f2157i) {
                    i3 = qVarD.E();
                }
                qVarD.c(i3);
                qVarD.Q();
            }
        } else if (z5) {
            Log.e("DeviceManager", "========================>>003 fixCamera videoId: " + qVarD.f2181i);
            qVarD.R();
            qVarD.a();
            qVarD.c(qVarD.E());
            qVarD.Q();
        } else {
            Log.e("DeviceManager", "========================>>002 fixCamera videoId: " + qVarD.f2181i);
            if (qVarD.f2190r) {
                qVarD.R();
                qVarD.a();
            }
        }
        return this.f2159k;
    }

    public String h(int i2) {
        return this.f2151c.get(i2, ProxyProperties.LOCAL_EXCL_LIST);
    }

    public boolean j(int i2, int i3, int i4, int i5, int i6) {
        boolean z2 = this.f2159k;
        if (!z2) {
            return z2;
        }
        int iC = c(i2);
        q qVarD = d(iC);
        Log.e("DeviceManager", "====>> imageParams() channel = " + i2 + " faceIndex = " + i3 + " brightness = " + i4 + " color = " + i5 + " contrast = " + i6 + " cameraid: " + iC + "  dev: " + qVarD);
        if (qVarD != null) {
            qVarD.h(i3, i4, i5, i6);
        }
        return this.f2159k;
    }

    public boolean k() {
        Log.e("DeviceManager", "========================>> in() enable = " + this.f2159k + " reversingCamera : " + this.f2156h + " chip size :" + this.f2152d.size());
        boolean z2 = this.f2159k;
        if (!z2) {
            return z2;
        }
        int size = this.f2152d.size();
        if (size <= 0) {
            return this.f2159k;
        }
        for (int i2 = 0; i2 < size; i2++) {
            q qVarD = d(this.f2152d.keyAt(i2));
            if (qVarD != null) {
                Log.e("DeviceManager", "========================>> call dev: " + qVarD + " in()  id : " + qVarD.f2180h);
                qVarD.H(false);
                qVarD.b();
            }
        }
        return this.f2159k;
    }

    public void l(e eVar) {
        if (!m() || this.f2153e.size() <= 0) {
            return;
        }
        int size = this.f2153e.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iKeyAt = this.f2153e.keyAt(i2);
            String strValueAt = this.f2153e.valueAt(i2);
            d dVarD = eVar.d(iKeyAt, strValueAt);
            StringBuilder sb = new StringBuilder();
            sb.append("========>>initVideoChips video chip cameraid: ");
            sb.append(iKeyAt);
            sb.append(" config : ");
            sb.append(dVarD == null ? WifiEnterpriseConfig.EMPTY_VALUE : dVarD.f2166a);
            sb.append(" name: ");
            sb.append(strValueAt);
            Log.e("DeviceManager", sb.toString());
            if (dVarD != null) {
                b(iKeyAt, strValueAt, dVarD);
            }
        }
        boolean zN = n();
        SparseArray<a> sparseArray = this.f2152d;
        int size2 = sparseArray == null ? 0 : sparseArray.size();
        b[] bVarArr = size2 > 0 ? new b[size2] : null;
        if (size2 > 0) {
            bVarArr = new b[size2];
            for (int i3 = 0; i3 < size2; i3++) {
                int iKeyAt2 = this.f2152d.keyAt(i3);
                a aVar = this.f2152d.get(iKeyAt2);
                bVarArr[i3] = new b(iKeyAt2, aVar == null ? 0 : aVar.f2160a.G);
            }
        }
        Log.e("DeviceManager", "========================>>initVideoChips video chip num: " + size2 + " size : " + size);
        if (size2 == 1) {
            B(this.f2152d.keyAt(0));
        }
        eVar.c(zN, bVarArr);
        if (this.f2150b == null) {
            return;
        }
        for (int i4 = 0; i4 < size2; i4++) {
            q qVar = this.f2152d.get(this.f2152d.keyAt(i4)).f2160a;
            if (qVar != null) {
                this.f2150b.x0(qVar);
            }
        }
    }

    public boolean m() {
        return this.f2159k;
    }

    public boolean n() {
        return this.f2152d.size() > 1;
    }

    public final int o(int i2) {
        return this.f2158j.get(i2, 0);
    }

    public boolean p(boolean z2, int i2) {
        Log.e("DeviceManager", "========================>> onReset() enable = " + z2 + " device: " + i2);
        boolean z3 = this.f2159k;
        if (!z3) {
            return z3;
        }
        q qVarD = d(i2);
        Log.e("DeviceManager", "========================>> onReset() enable = " + z2 + " device: " + i2 + " dev:" + qVarD);
        if (qVarD != null) {
            qVarD.J(z2);
            if (z2) {
                if (qVarD instanceof s) {
                    ((s) qVarD).f0();
                } else {
                    int iO = o(i2);
                    if (qVarD instanceof f1.a) {
                        iO = 10;
                    }
                    F(iO, iO);
                }
            }
        }
        return this.f2159k;
    }

    public boolean q(boolean z2) {
        Log.e("DeviceManager", "========================>> onReversing() enable = " + this.f2159k + " on: " + z2 + " reversingCamera: " + this.f2156h);
        if (!this.f2159k) {
            return false;
        }
        q qVarD = d(this.f2156h);
        Log.e("DeviceManager", "========================>> onReversing() ImageDevice2 dev = " + qVarD);
        if (qVarD != null) {
            qVarD.I(z2);
        }
        return this.f2159k;
    }

    public boolean r() {
        Log.e("DeviceManager", "========================>> out() enable = " + this.f2159k);
        boolean z2 = this.f2159k;
        if (!z2) {
            return z2;
        }
        int size = this.f2152d.size();
        if (size <= 0) {
            return this.f2159k;
        }
        for (int i2 = 0; i2 < size; i2++) {
            q qVarD = d(this.f2152d.keyAt(i2));
            if (qVarD != null) {
                qVarD.R();
                qVarD.d();
            }
        }
        return this.f2159k;
    }

    public boolean s() {
        SparseArray<String> sparseArray = this.f2153e;
        return sparseArray != null && sparseArray.size() > 1;
    }

    public int t(String str) {
        if (this.f2153e == null) {
            return -1;
        }
        int i2 = -1;
        for (int i3 = 0; i3 < this.f2153e.size(); i3++) {
            i2 = s0.j(str, this.f2153e.valueAt(i3)) ? i3 : -1;
            if (i2 >= 0) {
                break;
            }
        }
        return i2;
    }

    public void u(y.b bVar, int i2) {
        int size;
        if (this.f2159k && (size = this.f2152d.size()) > 0) {
            u0.i iVarL3 = u0.i.l3();
            x xVarL2 = iVarL3 != null ? iVarL3.L2() : null;
            for (int i3 = 0; i3 < size; i3++) {
                q qVarD = d(this.f2152d.keyAt(i3));
                if (!qVarD.C(i2, bVar)) {
                    if (i2 != 173) {
                        if (i2 != 174) {
                            switch (i2) {
                                case 68:
                                    int i4 = qVarD.f2182j;
                                    int i5 = i4 <= 0 ? 0 : 1;
                                    if (xVarL2 != null) {
                                        xVarL2.G(bVar, i2, qVarD.y(i4, i5));
                                    }
                                    break;
                                case 69:
                                    Log.e("Signal", "   ==========>>>register()  " + bVar + "  chipId : " + qVarD.f2180h + " videoId: " + qVarD.f2182j + " imageSignal: " + qVarD.f2186n);
                                    if (xVarL2 != null) {
                                        xVarL2.G(bVar, i2, qVarD.f2186n ? 1 : 0, qVarD.f2182j);
                                    }
                                    break;
                                case 70:
                                    Log.e("Signal", "   ==========>>>register()  " + bVar + "  chipId : " + qVarD.f2180h + " videoId: " + qVarD.f2182j + " ntscPal: " + qVarD.f2184l);
                                    if (xVarL2 != null) {
                                        xVarL2.G(bVar, i2, qVarD.f2184l, qVarD.f2182j);
                                    }
                                    break;
                            }
                        } else {
                            qVarD.C(i2, bVar);
                        }
                    } else if (qVarD.E) {
                        qVarD.U(bVar);
                    }
                }
            }
        }
    }

    public void v(c cVar) {
        this.f2150b = cVar;
    }

    public void w(int i2, int i3) {
        q qVarD = d(i3);
        if (qVarD != null) {
            this.f2154f.put(i2, i3);
            qVarD.j(i2);
        } else {
            throw new IllegalArgumentException("Chip id is " + i3 + ", ImageDevice2 is NULL!! ");
        }
    }

    public void x(boolean z2) {
        this.f2159k = z2;
    }

    public void y(int i2, q.b bVar) {
        q qVarD = d(i2);
        if (qVarD != null) {
            qVarD.L(bVar);
        }
    }

    public void z(int i2, q qVar) {
        a aVar = this.f2152d.get(i2, null);
        if (aVar == null) {
            this.f2152d.put(i2, new a(qVar));
        } else {
            if (aVar.a(qVar)) {
                return;
            }
            aVar.f2160a = qVar;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f2166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Handler f2168c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Class<? extends q> f2169d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Class<? extends p1.a> f2170e;

        public d(String str, int i2, Class<? extends q> cls) {
            this.f2166a = ProxyProperties.LOCAL_EXCL_LIST;
            this.f2167b = -1;
            this.f2168c = null;
            this.f2169d = null;
            this.f2170e = o1.n.class;
            this.f2166a = str;
            this.f2167b = i2;
            this.f2169d = cls;
        }

        public void a(Handler handler) {
            this.f2168c = handler;
        }

        public String toString() {
            return "IC Cfg : [ " + this.f2169d + " " + this.f2166a + String.format(" %02X ]", Integer.valueOf(this.f2167b));
        }

        public d(String str, int i2, Class<? extends q> cls, Class<? extends p1.a> cls2) {
            this(str, i2, cls);
            this.f2170e = cls2;
        }
    }
}
