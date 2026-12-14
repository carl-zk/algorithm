package com;

import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OperationsPerInvocation;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Threads;
import org.openjdk.jmh.annotations.Warmup;
import org.openjdk.jmh.infra.Blackhole;

/**
 * Scope.Benchmark          share state objects, 配合 @Setup/@TearDown
 * Scope.Thread             each thread has its own state objects
 *
 * @auther carl
 */
@State(Scope.Thread)
public class RenchmarkDemo {

	/**
	 * two jvms:
	 * 1st jvm -> exit
	 * 2nd jvm -> exit
	 */
	@Fork(2)
	@Benchmark
	public void test() {

	}

	/**
	 * concurrent 2 threads per fork
	 */
	@Threads(2)
	@Benchmark
	public void test2() {

	}


	@Benchmark
	@Warmup(iterations = 1, time = 1)
	@Measurement(iterations = 2, time = 1)
	@Fork(1)
	public void measureName2(Blackhole bh) {
		bh.consume(123);
	}

	int count = 0;  // state object

	/**
	 * JMH parameter         Controls
	 *
	 * iterations            Number of benchmark rounds
	 *
	 * time                  Duration of each round
	 *
	 * @Benchmark Method repeatedly executed during each round
	 *
	 * @OperationsPerInvocation Number of logical operations represented by one invocation
	 *
	 * @param bh
	 */
	@Warmup(iterations = 1, time = 1)
	@Measurement(iterations = 1, time = 1) // 一轮，每轮大概1s
	@Benchmark
	@BenchmarkMode({Mode.AverageTime})
	@OutputTimeUnit(TimeUnit.NANOSECONDS)
	@OperationsPerInvocation(10) // 里面有个循环10，求每次耗时
	@Fork(2)         // 独立的2个jvm
	@Threads(1)     // 每次 1个线程
	public void measureName(Blackhole bh) {
		for (count = 0; count < 10; count++) {
			System.out.println("hello world");
		}
	}

}