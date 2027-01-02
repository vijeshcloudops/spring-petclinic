package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;

class CoverageDemoTests {

	@Test
	void coversHalf() {
		CoverageDemo demo = new CoverageDemo();
		demo.add1(1);
		demo.add2(1);
		demo.add3(1);
		demo.add4(1);
		demo.add5(1);
		demo.add6(1);
	}

}
