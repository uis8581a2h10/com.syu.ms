package z;

import o1.e0;
import o1.f0;
import o1.q;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f18172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e0 f18173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f18174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18176e;

    public b(f0 f0Var, e0 e0Var, q qVar, int i2) {
        this.f18172a = f0Var;
        this.f18173b = e0Var;
        this.f18174c = qVar;
        this.f18175d = i2;
        this.f18176e = e0Var.a();
    }

    public void a() {
        this.f18172a.c();
        this.f18173b.f(-1);
    }

    public void b() {
        this.f18173b.f(this.f18176e);
        this.f18173b.g(this.f18175d);
        this.f18172a.d(this.f18173b, this.f18174c);
    }
}
