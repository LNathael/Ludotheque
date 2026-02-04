package fr.eni.demoEntites.bo;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name="PERSONNE_OTM")
@NoArgsConstructor
@RequiredArgsConstructor
@Data
public class Personne {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@NonNull
	private String nom;

	@NonNull
	private String prenom;

	@OneToMany(cascade = CascadeType.ALL, fetch=FetchType.EAGER, orphanRemoval = true)
	@JoinColumn(name="pers_id")
	private List<Adresse> adresses= new ArrayList<Adresse>();
	
	private LocalDate dateNaissance;
	
	@Transient
	private int age;
	

	public void addAdresse(Adresse a) {
		adresses.add(a);
	}

	@Override
	public String toString() {
		return "Personne [id=" + id + ", nom=" + nom + ", prenom=" + prenom + ", adresses=" + adresses + "]";
	}
	
	
}
