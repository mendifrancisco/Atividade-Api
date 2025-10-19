package serratec.music.enums;

public enum GeneroMusical {
	    ROCK("Rock"),
	    POP("Pop"),
	    SAMBA("Samba"),
	    FUNK("Funk"),
	    SERTANEJO("Sertanejo");

	    private String descricao;

	    GeneroMusical(String descricao) {
	        this.descricao = descricao;
	    }

	    public String getDescricao() {
	        return descricao;
	    }
	}

