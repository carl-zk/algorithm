package com.program.design.challenging;

import java.util.concurrent.ThreadLocalRandom;

import com.programe.design.challenging.ThreeStakesToTriangle;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 *
 * @author carl
 * @date 12/14/26 11:05 PM
 */
public class ThreeStakesToTriangleTest {

	static int[] arr;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		arr = new int[100];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = ThreadLocalRandom.current().nextInt(0, 10000);
		}
	}

	@Test
	public void testThreeStakesToTriangle() {
		ThreeStakesToTriangle triangle = new ThreeStakesToTriangle(arr);
		System.out.println(triangle.canForm());
	}

	@Test
	public void testThreeStakesToTriangle2() {
		ThreeStakesToTriangle triangle = new ThreeStakesToTriangle(arr);
		System.out.println(triangle.canForm2());
	}

	@Test
	public void testThreeStakesToTriangle3() {
		ThreeStakesToTriangle triangle = new ThreeStakesToTriangle(arr);
		System.out.println(triangle.canForm3());
	}
}