package com.android.internal.app;

import android.app.backup.FullBackup;
import android.content.Context;
import android.hardware.Camera;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.util.ArrayMap;
import android.util.Slog;
import android.util.SparseArray;
import android.webkit.WebViewFactory;
import dalvik.system.VMRuntime;
import j.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessStats implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f896c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f904k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f905l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f906m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f908o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int[] f909p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f910q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayMap<String, Integer> f911r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList<String> f912s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f887t = {0, 1, 2, 3};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f888u = {0, 4};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f889v = {0, 1, 2, 3, 4, 5, 6, 7, 8};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f890w = {2, 3, 4, 5, 6, 7, 8};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f891x = {0, 0, 1, 2, 3, 4, 5, 6, 8, 9, 10, 11, 12, 13};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f892y = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String[] f893z = {"Persist", "Top    ", "ImpFg  ", "ImpBg  ", "Backup ", "HeavyWt", "Service", "ServRst", "Receivr", "Home   ", "LastAct", "CchAct ", "CchCAct", "CchEmty"};
    public static final String[] A = {"off", Camera.Parameters.FLASH_MODE_ON};
    public static final String[] B = {"norm", "mod", "low", "crit"};
    public static final String[] C = {"pers", "top", "impfg", "impbg", Context.BACKUP_SERVICE, "heavy", "service", "service-rs", "receiver", CalendarContract.CalendarCache.TIMEZONE_TYPE_HOME, "lastact", "cch-activity", "cch-aclient", "cch-empty"};
    public static final String[] D = {"0", "1"};
    public static final String[] E = {"n", "m", "l", FullBackup.CACHE_TREE_TOKEN};
    public static final String[] F = {"p", "t", FullBackup.DATA_TREE_TOKEN, "b", "u", "w", "s", "x", FullBackup.ROOT_TREE_TOKEN, "h", "l", FullBackup.APK_TREE_TOKEN, FullBackup.CACHE_TREE_TOKEN, "e"};
    public static int G = 0;
    public static int H = 255;
    public static int I = 8;
    public static int J = 255;
    public static int K = 16;
    public static int L = 65535;
    public static final Parcelable.Creator<ProcessStats> CREATOR = new a();
    public static final int[] M = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l<c> f897d = new l<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l<d> f898e = new l<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f899f = new long[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f900g = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<long[]> f907n = new ArrayList<>();

    public static class a implements Parcelable.Creator<ProcessStats> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ProcessStats createFromParcel(Parcel parcel) {
            return new ProcessStats(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProcessStats[] newArray(int i2) {
            return new ProcessStats[i2];
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ProcessStats f913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f916d;

        public b(ProcessStats processStats, String str) {
            this.f913a = processStats;
            this.f914b = str;
        }

        public void a(int i2, long j2) {
            int iB;
            int iD = ProcessStats.d(this.f915c, this.f916d, i2);
            if (iD >= 0) {
                iB = this.f915c[iD];
            } else {
                ProcessStats processStats = this.f913a;
                processStats.f909p = this.f915c;
                processStats.f910q = this.f916d;
                iB = processStats.b(~iD, i2, 1);
                ProcessStats processStats2 = this.f913a;
                this.f915c = processStats2.f909p;
                this.f916d = processStats2.f910q;
            }
            long[] jArr = this.f913a.f907n.get((iB >> ProcessStats.I) & ProcessStats.J);
            int i3 = (iB >> ProcessStats.K) & ProcessStats.L;
            jArr[i3] = jArr[i3] + j2;
        }

        public boolean b(Parcel parcel) {
            int[] iArrL = this.f913a.l(parcel, this.f914b, "durations");
            this.f915c = iArrL;
            if (iArrL == ProcessStats.M) {
                return false;
            }
            this.f916d = iArrL != null ? iArrL.length : 0;
            return true;
        }

        public void c() {
            this.f915c = null;
            this.f916d = 0;
        }

        public void d(Parcel parcel) {
            parcel.writeInt(this.f916d);
            for (int i2 = 0; i2 < this.f916d; i2++) {
                parcel.writeInt(this.f915c[i2]);
            }
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayMap<String, d> f917a = new ArrayMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayMap<String, e> f918b = new ArrayMap<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f920d;

        public c(String str, int i2) {
            this.f920d = i2;
            this.f919c = str;
        }
    }

    public static final class e extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f941e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f942f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public d f943g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Object f944h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f945i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f946j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f947k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f948l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f949m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f950n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f951o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f952p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f953q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public long f954r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f955s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f956t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public long f957u;

        public e(ProcessStats processStats, String str, String str2, String str3, d dVar) {
            super(processStats, str2);
            this.f946j = -1;
            this.f950n = -1;
            this.f953q = -1;
            this.f956t = -1;
            this.f941e = str;
            this.f942f = str3;
            this.f943g = dVar;
        }

        public void e(long j2) {
            int i2 = this.f946j;
            if (i2 != -1) {
                a((i2 * 4) + 0, j2 - this.f947k);
                this.f947k = j2;
            }
            int i3 = this.f950n;
            if (i3 != -1) {
                a((i3 * 4) + 1, j2 - this.f951o);
                this.f951o = j2;
            }
            int i4 = this.f953q;
            if (i4 != -1) {
                a((i4 * 4) + 2, j2 - this.f954r);
                this.f954r = j2;
            }
            int i5 = this.f956t;
            if (i5 != -1) {
                a((i5 * 4) + 3, j2 - this.f957u);
                this.f957u = j2;
            }
        }

        public boolean f() {
            return this.f944h != null || this.f948l;
        }

        public boolean g(Parcel parcel) {
            if (!b(parcel)) {
                return false;
            }
            this.f945i = parcel.readInt();
            this.f949m = parcel.readInt();
            this.f952p = parcel.readInt();
            this.f955s = parcel.readInt();
            return true;
        }

        public void h(long j2) {
            c();
            this.f945i = this.f946j != -1 ? 1 : 0;
            this.f949m = this.f950n != -1 ? 1 : 0;
            this.f952p = this.f953q != -1 ? 1 : 0;
            this.f955s = this.f956t == -1 ? 0 : 1;
            this.f957u = j2;
            this.f954r = j2;
            this.f951o = j2;
            this.f947k = j2;
        }

        public void i(Parcel parcel, long j2) {
            d(parcel);
            parcel.writeInt(this.f945i);
            parcel.writeInt(this.f949m);
            parcel.writeInt(this.f952p);
            parcel.writeInt(this.f955s);
        }

        public String toString() {
            return "ServiceState{" + Integer.toHexString(System.identityHashCode(this)) + " " + this.f914b + " pkg=" + this.f941e + " proc=" + Integer.toHexString(System.identityHashCode(this)) + "}";
        }
    }

    public ProcessStats(Parcel parcel) {
        m();
        k(parcel);
    }

    public static int d(int[] iArr, int i2, int i3) {
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = (iArr[i6] >> G) & H;
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static String g(int i2) {
        StringBuilder sb = new StringBuilder(16);
        sb.append(FullBackup.APK_TREE_TOKEN);
        sb.append((i2 >> I) & J);
        sb.append("i");
        sb.append((i2 >> K) & L);
        sb.append("t");
        sb.append((i2 >> G) & H);
        return sb.toString();
    }

    public int b(int i2, int i3, int i4) {
        int[] iArr = this.f909p;
        int length = iArr != null ? iArr.length : 0;
        if (this.f910q >= length) {
            int[] iArr2 = new int[u.a.h(length + 1)];
            if (length > 0) {
                System.arraycopy(this.f909p, 0, iArr2, 0, length);
            }
            this.f909p = iArr2;
        }
        int i5 = this.f910q;
        if (i5 > 0 && i5 - i2 != 0) {
            int[] iArr3 = this.f909p;
            System.arraycopy(iArr3, i2, iArr3, i2 + 1, i5 - i2);
        }
        int iC = c(i4);
        this.f909p[i2] = i3 | iC;
        this.f910q++;
        return iC;
    }

    public int c(int i2) {
        int size = this.f907n.size() - 1;
        if (this.f908o + i2 > this.f907n.get(size).length) {
            this.f907n.add(new long[4096]);
            size++;
            this.f908o = 0;
        }
        int i3 = size << I;
        int i4 = this.f908o;
        int i5 = i3 | (i4 << K);
        this.f908o = i4 + i2;
        return i5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void e() {
        this.f895b = DateFormat.format("yyyy-MM-dd-HH-mm-ss", this.f902i).toString();
    }

    public boolean f(boolean z2) {
        boolean z3;
        String str = SystemProperties.get("persist.sys.dalvik.vm.lib", VMRuntime.getRuntime().vmLibrary());
        if (Objects.equals(str, this.f905l)) {
            z3 = false;
        } else {
            if (z2) {
                this.f905l = str;
            }
            z3 = true;
        }
        String str2 = WebViewFactory.useExperimentalWebView() ? "chromeview" : "webview";
        if (str2.equals(this.f906m)) {
            return z3;
        }
        if (!z2) {
            return true;
        }
        this.f906m = str2;
        return true;
    }

    public final boolean h(Parcel parcel, int i2, String str) {
        int i3 = parcel.readInt();
        if (i3 == i2) {
            return true;
        }
        this.f894a = "bad " + str + ": " + i3;
        return false;
    }

    public final String i(Parcel parcel, int i2) {
        if (i2 <= 9) {
            return parcel.readString();
        }
        int i3 = parcel.readInt();
        if (i3 >= 0) {
            return this.f912s.get(i3);
        }
        int i4 = ~i3;
        String string = parcel.readString();
        while (this.f912s.size() <= i4) {
            this.f912s.add(null);
        }
        this.f912s.set(i4, string);
        return string;
    }

    public final void j(Parcel parcel, int i2, long[] jArr, int i3) {
        if (i2 <= 10) {
            parcel.readLongArray(jArr);
            return;
        }
        int length = jArr.length;
        if (i3 > length) {
            throw new RuntimeException("bad array lengths: got " + i3 + " array is " + length);
        }
        int i4 = 0;
        while (i4 < i3) {
            int i5 = parcel.readInt();
            if (i5 >= 0) {
                jArr[i4] = i5;
            } else {
                jArr[i4] = ((long) parcel.readInt()) | (((long) (~i5)) << 32);
            }
            i4++;
        }
        while (i4 < length) {
            jArr[i4] = 0;
            i4++;
        }
    }

    public void k(Parcel parcel) {
        boolean z2 = false;
        boolean z3 = this.f897d.b().size() > 0 || this.f898e.b().size() > 0;
        if (z3) {
            o();
        }
        if (h(parcel, 1347638355, "magic number")) {
            int i2 = parcel.readInt();
            if (i2 != 13) {
                this.f894a = "bad version: " + i2;
                return;
            }
            if (h(parcel, 14, "state count") && h(parcel, 8, "adj count") && h(parcel, 7, "pss count") && h(parcel, 4096, "longs size")) {
                this.f912s = new ArrayList<>();
                this.f902i = parcel.readLong();
                e();
                this.f903j = parcel.readLong();
                this.f904k = parcel.readLong();
                this.f905l = parcel.readString();
                this.f906m = parcel.readString();
                this.f896c = parcel.readInt();
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                this.f907n.clear();
                for (int i5 = 0; i5 < i3 - 1; i5++) {
                    while (i5 >= this.f907n.size()) {
                        this.f907n.add(new long[4096]);
                    }
                    j(parcel, i2, this.f907n.get(i5), 4096);
                }
                long[] jArr = new long[4096];
                this.f908o = i4;
                j(parcel, i2, jArr, i4);
                this.f907n.add(jArr);
                long[] jArr2 = this.f899f;
                j(parcel, i2, jArr2, jArr2.length);
                int i6 = parcel.readInt();
                if (i6 < 0) {
                    this.f894a = "bad process count: " + i6;
                    return;
                }
                while (i6 > 0) {
                    i6--;
                    String strI = i(parcel, i2);
                    if (strI == null) {
                        this.f894a = "bad process name";
                        return;
                    }
                    int i7 = parcel.readInt();
                    if (i7 < 0) {
                        this.f894a = "bad uid count: " + i7;
                        return;
                    }
                    while (i7 > 0) {
                        i7--;
                        int i8 = parcel.readInt();
                        if (i8 < 0) {
                            this.f894a = "bad uid: " + i8;
                            return;
                        }
                        String strI2 = i(parcel, i2);
                        if (strI2 == null) {
                            this.f894a = "bad process package name";
                            return;
                        }
                        d dVarA = z3 ? this.f898e.a(strI, i8) : null;
                        if (dVarA == null) {
                            dVarA = new d(this, strI2, i8, strI);
                            if (!dVarA.h(parcel, true)) {
                                return;
                            }
                        } else if (!dVarA.h(parcel, false)) {
                            return;
                        }
                        this.f898e.c(strI, i8, dVarA);
                    }
                }
                int i9 = parcel.readInt();
                if (i9 < 0) {
                    this.f894a = "bad package count: " + i9;
                    return;
                }
                while (i9 > 0) {
                    int i10 = i9 - 1;
                    String strI3 = i(parcel, i2);
                    if (strI3 == null) {
                        this.f894a = "bad package name";
                        return;
                    }
                    int i11 = parcel.readInt();
                    if (i11 < 0) {
                        this.f894a = "bad uid count: " + i11;
                        return;
                    }
                    while (i11 > 0) {
                        int i12 = i11 - 1;
                        int i13 = parcel.readInt();
                        if (i13 < 0) {
                            this.f894a = "bad uid: " + i13;
                            return;
                        }
                        c cVar = new c(strI3, i13);
                        this.f897d.c(strI3, i13, cVar);
                        int i14 = parcel.readInt();
                        if (i14 < 0) {
                            this.f894a = "bad package process count: " + i14;
                            return;
                        }
                        while (i14 > 0) {
                            i14--;
                            String strI4 = i(parcel, i2);
                            if (strI4 == null) {
                                this.f894a = "bad package process name";
                                return;
                            }
                            int i15 = parcel.readInt();
                            d dVarA2 = this.f898e.a(strI4, i13);
                            if (dVarA2 == null) {
                                this.f894a = "no common proc: " + strI4;
                                return;
                            }
                            if (i15 != 0) {
                                d dVar = z3 ? cVar.f917a.get(strI4) : null;
                                if (dVar == null) {
                                    dVar = new d(dVarA2, strI3, i13, strI4, 0L);
                                    if (!dVar.h(parcel, true)) {
                                        return;
                                    }
                                } else if (!dVar.h(parcel, z2)) {
                                    return;
                                }
                                cVar.f917a.put(strI4, dVar);
                            } else {
                                cVar.f917a.put(strI4, dVarA2);
                            }
                        }
                        int i16 = parcel.readInt();
                        if (i16 < 0) {
                            this.f894a = "bad package service count: " + i16;
                            return;
                        }
                        while (i16 > 0) {
                            int i17 = i16 - 1;
                            String string = parcel.readString();
                            if (string == null) {
                                this.f894a = "bad package service name";
                                return;
                            }
                            String strI5 = i2 > 9 ? i(parcel, i2) : null;
                            e eVar = z3 ? cVar.f918b.get(string) : null;
                            if (eVar == null) {
                                eVar = new e(this, strI3, string, strI5, null);
                            }
                            if (!eVar.g(parcel)) {
                                return;
                            }
                            cVar.f918b.put(string, eVar);
                            cVar = cVar;
                            i16 = i17;
                            strI3 = strI3;
                            z2 = false;
                        }
                        i11 = i12;
                    }
                    i9 = i10;
                }
                this.f912s = null;
            }
        }
    }

    public final int[] l(Parcel parcel, String str, String str2) {
        int i2 = parcel.readInt();
        if (i2 < 0) {
            Slog.w("ProcessStats", "Ignoring existing stats; bad " + str2 + " table size: " + i2);
            return M;
        }
        if (i2 == 0) {
            return null;
        }
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = parcel.readInt();
            if (!p(iArr[i3])) {
                Slog.w("ProcessStats", "Ignoring existing stats; bad " + str2 + " table entry: " + g(iArr[i3]));
                return null;
            }
        }
        return iArr;
    }

    public void m() {
        n();
        this.f897d.b().clear();
        this.f898e.b().clear();
        this.f900g = -1;
        this.f901h = 0L;
    }

    public final void n() {
        this.f902i = System.currentTimeMillis();
        e();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f904k = jElapsedRealtime;
        this.f903j = jElapsedRealtime;
        this.f907n.clear();
        this.f907n.add(new long[4096]);
        this.f908o = 0;
        Arrays.fill(this.f899f, 0L);
        this.f901h = 0L;
        this.f894a = null;
        this.f896c = 0;
        f(true);
    }

    public void o() {
        n();
        long jUptimeMillis = SystemClock.uptimeMillis();
        ArrayMap<String, SparseArray<d>> arrayMapB = this.f898e.b();
        for (int size = arrayMapB.size() - 1; size >= 0; size--) {
            SparseArray<d> sparseArrayValueAt = arrayMapB.valueAt(size);
            for (int size2 = sparseArrayValueAt.size() - 1; size2 >= 0; size2--) {
                if (sparseArrayValueAt.valueAt(size2).f()) {
                    sparseArrayValueAt.valueAt(size2).i(jUptimeMillis);
                } else {
                    sparseArrayValueAt.valueAt(size2).g();
                    sparseArrayValueAt.removeAt(size2);
                }
            }
            if (sparseArrayValueAt.size() <= 0) {
                arrayMapB.removeAt(size);
            }
        }
        ArrayMap<String, SparseArray<c>> arrayMapB2 = this.f897d.b();
        for (int size3 = arrayMapB2.size() - 1; size3 >= 0; size3--) {
            SparseArray<c> sparseArrayValueAt2 = arrayMapB2.valueAt(size3);
            for (int size4 = sparseArrayValueAt2.size() - 1; size4 >= 0; size4--) {
                c cVarValueAt = sparseArrayValueAt2.valueAt(size4);
                for (int size5 = cVarValueAt.f917a.size() - 1; size5 >= 0; size5--) {
                    d dVarValueAt = cVarValueAt.f917a.valueAt(size5);
                    if (dVarValueAt.f() || dVarValueAt.f921e.f()) {
                        dVarValueAt.i(jUptimeMillis);
                    } else {
                        cVarValueAt.f917a.valueAt(size5).g();
                        cVarValueAt.f917a.removeAt(size5);
                    }
                }
                for (int size6 = cVarValueAt.f918b.size() - 1; size6 >= 0; size6--) {
                    e eVarValueAt = cVarValueAt.f918b.valueAt(size6);
                    if (eVarValueAt.f()) {
                        eVarValueAt.h(jUptimeMillis);
                    } else {
                        cVarValueAt.f918b.removeAt(size6);
                    }
                }
                if (cVarValueAt.f917a.size() <= 0 && cVarValueAt.f918b.size() <= 0) {
                    sparseArrayValueAt2.removeAt(size4);
                }
            }
            if (sparseArrayValueAt2.size() <= 0) {
                arrayMapB2.removeAt(size3);
            }
        }
        this.f901h = jUptimeMillis;
    }

    public boolean p(int i2) {
        return ((i2 >> I) & J) < this.f907n.size() && ((i2 >> K) & L) < 4096;
    }

    public final void q(Parcel parcel, String str) {
        Integer num = this.f911r.get(str);
        if (num != null) {
            parcel.writeInt(num.intValue());
            return;
        }
        Integer numValueOf = Integer.valueOf(this.f911r.size());
        this.f911r.put(str, numValueOf);
        parcel.writeInt(~numValueOf.intValue());
        parcel.writeString(str);
    }

    public final void r(Parcel parcel, long[] jArr, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = jArr[i3];
            if (j2 < 0) {
                Slog.w("ProcessStats", "Time val negative: " + j2);
                j2 = 0L;
            }
            if (j2 <= 2147483647L) {
                parcel.writeInt((int) j2);
            } else {
                parcel.writeInt(~((int) (2147483647L & (j2 >> 32))));
                parcel.writeInt((int) (j2 & 268435455));
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int i3;
        long jUptimeMillis = SystemClock.uptimeMillis();
        parcel.writeInt(1347638355);
        parcel.writeInt(13);
        parcel.writeInt(14);
        parcel.writeInt(8);
        parcel.writeInt(7);
        parcel.writeInt(4096);
        this.f911r = new ArrayMap<>(this.f898e.f3026a.size());
        ArrayMap<String, SparseArray<d>> arrayMapB = this.f898e.b();
        int size = arrayMapB.size();
        for (int i4 = 0; i4 < size; i4++) {
            SparseArray<d> sparseArrayValueAt = arrayMapB.valueAt(i4);
            int size2 = sparseArrayValueAt.size();
            for (int i5 = 0; i5 < size2; i5++) {
                sparseArrayValueAt.valueAt(i5).e(jUptimeMillis);
            }
        }
        ArrayMap<String, SparseArray<c>> arrayMapB2 = this.f897d.b();
        int size3 = arrayMapB2.size();
        for (int i6 = 0; i6 < size3; i6++) {
            SparseArray<c> sparseArrayValueAt2 = arrayMapB2.valueAt(i6);
            int size4 = sparseArrayValueAt2.size();
            int i7 = 0;
            while (i7 < size4) {
                c cVarValueAt = sparseArrayValueAt2.valueAt(i7);
                int size5 = cVarValueAt.f917a.size();
                int i8 = 0;
                while (i8 < size5) {
                    d dVarValueAt = cVarValueAt.f917a.valueAt(i8);
                    SparseArray<c> sparseArray = sparseArrayValueAt2;
                    if (dVarValueAt.f921e != dVarValueAt) {
                        dVarValueAt.e(jUptimeMillis);
                    }
                    i8++;
                    sparseArrayValueAt2 = sparseArray;
                }
                SparseArray<c> sparseArray2 = sparseArrayValueAt2;
                int size6 = cVarValueAt.f918b.size();
                for (int i9 = 0; i9 < size6; i9++) {
                    cVarValueAt.f918b.valueAt(i9).e(jUptimeMillis);
                }
                i7++;
                sparseArrayValueAt2 = sparseArray2;
            }
        }
        parcel.writeLong(this.f902i);
        parcel.writeLong(this.f903j);
        parcel.writeLong(this.f904k);
        parcel.writeString(this.f905l);
        parcel.writeString(this.f906m);
        parcel.writeInt(this.f896c);
        parcel.writeInt(this.f907n.size());
        parcel.writeInt(this.f908o);
        int i10 = 0;
        while (true) {
            i3 = 1;
            if (i10 >= this.f907n.size() - 1) {
                break;
            }
            long[] jArr = this.f907n.get(i10);
            r(parcel, jArr, jArr.length);
            i10++;
        }
        ArrayList<long[]> arrayList = this.f907n;
        r(parcel, arrayList.get(arrayList.size() - 1), this.f908o);
        int i11 = this.f900g;
        if (i11 != -1) {
            long[] jArr2 = this.f899f;
            jArr2[i11] = jArr2[i11] + (jUptimeMillis - this.f901h);
            this.f901h = jUptimeMillis;
        }
        long[] jArr3 = this.f899f;
        r(parcel, jArr3, jArr3.length);
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            q(parcel, arrayMapB.keyAt(i12));
            SparseArray<d> sparseArrayValueAt3 = arrayMapB.valueAt(i12);
            int size7 = sparseArrayValueAt3.size();
            parcel.writeInt(size7);
            for (int i13 = 0; i13 < size7; i13++) {
                parcel.writeInt(sparseArrayValueAt3.keyAt(i13));
                d dVarValueAt2 = sparseArrayValueAt3.valueAt(i13);
                q(parcel, dVarValueAt2.f922f);
                dVarValueAt2.j(parcel, jUptimeMillis);
            }
        }
        parcel.writeInt(size3);
        int i14 = 0;
        while (i14 < size3) {
            q(parcel, arrayMapB2.keyAt(i14));
            SparseArray<c> sparseArrayValueAt4 = arrayMapB2.valueAt(i14);
            int size8 = sparseArrayValueAt4.size();
            parcel.writeInt(size8);
            int i15 = 0;
            while (i15 < size8) {
                parcel.writeInt(sparseArrayValueAt4.keyAt(i15));
                c cVarValueAt2 = sparseArrayValueAt4.valueAt(i15);
                int size9 = cVarValueAt2.f917a.size();
                parcel.writeInt(size9);
                for (int i16 = 0; i16 < size9; i16++) {
                    q(parcel, cVarValueAt2.f917a.keyAt(i16));
                    d dVarValueAt3 = cVarValueAt2.f917a.valueAt(i16);
                    if (dVarValueAt3.f921e == dVarValueAt3) {
                        parcel.writeInt(0);
                    } else {
                        parcel.writeInt(i3);
                        dVarValueAt3.j(parcel, jUptimeMillis);
                    }
                }
                int size10 = cVarValueAt2.f918b.size();
                parcel.writeInt(size10);
                for (int i17 = 0; i17 < size10; i17++) {
                    parcel.writeString(cVarValueAt2.f918b.keyAt(i17));
                    e eVarValueAt = cVarValueAt2.f918b.valueAt(i17);
                    q(parcel, eVarValueAt.f942f);
                    eVarValueAt.i(parcel, jUptimeMillis);
                }
                i15++;
                i3 = 1;
            }
            i14++;
            i3 = 1;
        }
        this.f911r = null;
    }

    public static final class d extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final d f921e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f922f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f923g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f924h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f925i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f926j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f927k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int[] f928l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f929m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f930n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f931o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f932p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f933q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f934r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f935s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public long f936t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public long f937u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public long f938v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f939w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f940x;

        public d(ProcessStats processStats, String str, int i2, String str2) {
            super(processStats, str2);
            this.f924h = -1;
            this.f926j = -1;
            this.f921e = this;
            this.f922f = str;
            this.f923g = i2;
        }

        public void e(long j2) {
            int i2 = this.f924h;
            if (i2 != -1) {
                long j3 = j2 - this.f925i;
                if (j3 > 0) {
                    a(i2, j3);
                }
            }
            this.f925i = j2;
        }

        public boolean f() {
            return this.f930n || this.f931o > 0 || this.f932p > 0 || this.f924h != -1;
        }

        public void g() {
            this.f940x = true;
        }

        public boolean h(Parcel parcel, boolean z2) {
            boolean z3 = parcel.readInt() != 0;
            if (z2) {
                this.f939w = z3;
            }
            if (!b(parcel)) {
                return false;
            }
            int[] iArrL = this.f913a.l(parcel, this.f914b, "pss");
            this.f928l = iArrL;
            if (iArrL == ProcessStats.M) {
                return false;
            }
            this.f929m = iArrL != null ? iArrL.length : 0;
            this.f933q = parcel.readInt();
            this.f934r = parcel.readInt();
            int i2 = parcel.readInt();
            this.f935s = i2;
            if (i2 > 0) {
                this.f936t = parcel.readLong();
                this.f937u = parcel.readLong();
                this.f938v = parcel.readLong();
            } else {
                this.f938v = 0L;
                this.f937u = 0L;
                this.f936t = 0L;
            }
            return true;
        }

        public void i(long j2) {
            c();
            this.f925i = j2;
            this.f926j = -1;
            this.f927k = 0L;
            this.f928l = null;
            this.f929m = 0;
            this.f933q = 0;
            this.f934r = 0;
            this.f935s = 0;
            this.f938v = 0L;
            this.f937u = 0L;
            this.f936t = 0L;
        }

        public void j(Parcel parcel, long j2) {
            parcel.writeInt(this.f939w ? 1 : 0);
            d(parcel);
            parcel.writeInt(this.f929m);
            for (int i2 = 0; i2 < this.f929m; i2++) {
                parcel.writeInt(this.f928l[i2]);
            }
            parcel.writeInt(this.f933q);
            parcel.writeInt(this.f934r);
            parcel.writeInt(this.f935s);
            if (this.f935s > 0) {
                parcel.writeLong(this.f936t);
                parcel.writeLong(this.f937u);
                parcel.writeLong(this.f938v);
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("ProcessState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" ");
            sb.append(this.f914b);
            sb.append("/");
            sb.append(this.f923g);
            sb.append(" pkg=");
            sb.append(this.f922f);
            if (this.f939w) {
                sb.append(" (multi)");
            }
            if (this.f921e != this) {
                sb.append(" (sub)");
            }
            sb.append("}");
            return sb.toString();
        }

        public d(d dVar, String str, int i2, String str2, long j2) {
            super(dVar.f913a, str2);
            this.f924h = -1;
            this.f926j = -1;
            this.f921e = dVar;
            this.f922f = str;
            this.f923g = i2;
            this.f924h = dVar.f924h;
            this.f925i = j2;
        }
    }
}
