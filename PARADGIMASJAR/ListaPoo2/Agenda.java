package ED1.PARADGIMASJAR.ListaPoo2;

import java.util.ArrayList;

public class Agenda {

	private ArrayList<Contato> contatos;

	public void ExibirContatos() {
		for (int i = 0; i < contatos.size(); i++) {
			System.out.println(contatos.get(i).getNome());
			System.out.println(contatos.get(i).getEmail());
			System.out.println(contatos.get(i).getListDeTelefones());
			System.out.println(contatos.get(i).getEnderecoComercial());
			System.out.println(contatos.get(i).getEnderecoResidencial());
		}

	}

	public void TotalCadastros() {
		System.out.println(contatos.size());
	}

	public void BuscarContatoNome(String nome) {
		for (int i = 0; i < contatos.size(); i++) {
			if (contatos.get(i).getNome().equals(nome)) {
				System.out.println(contatos.get(i).getNome());
				System.out.println(contatos.get(i).getEmail());
				System.out.println(contatos.get(i).getListDeTelefones());
				System.out.println(contatos.get(i).getEnderecoComercial());
				System.out.println(contatos.get(i).getEnderecoResidencial());
			}
		}
	}

	public void OrdenacaoAlfabetica() {
		for (int i = 0; i < contatos.size(); i++) {
			if (contatos.get(i).getNome().compareTo(contatos.get(i + 1).getNome()) > 0) {
				contatos.setNome(i,contatos.get(i+1))

			} else {
				contatos.setNome(i+1,contatos.get(i))
			}

		}

	}

}
