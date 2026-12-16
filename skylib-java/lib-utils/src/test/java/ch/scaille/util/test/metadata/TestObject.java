package ch.scaille.util.test.metadata;

import lombok.Getter;

public class TestObject {

		@Getter
        private int valA;
		private final int valB = 456;
		public int valC;
		@SuppressWarnings("unused")
		public final int valD = 123;

        @SuppressWarnings("unused")
		public void setValA(int valA) {
			this.valA = valA;
		}

		@SuppressWarnings("unused")
		public int getValB() {
			return valB;
		}

	}