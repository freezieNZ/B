package fr.uge.legoandbeer;

import java.util.Objects;

public final record Lego(int quantity, String name) implements Article{
	
	public Lego{
		if(quantity <= 0 ) {
			throw new IllegalArgumentException();
		}
		Objects.requireNonNull(name);
	}
	
	public int quantity() {
		return this.quantity;
	}
	
	public String name() {
		return this.name;
	}
}
