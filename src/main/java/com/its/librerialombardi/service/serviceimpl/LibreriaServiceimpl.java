package com.its.librerialombardi.service.serviceimpl;

import com.its.librerialombardi.entity.Libro;
import com.its.librerialombardi.service.LibreriaService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibreriaServiceimpl implements LibreriaService {

    private List<Libro> libri = new ArrayList<>();

    public LibreriaServiceimpl () {
        Libro libro1 = new Libro();
        libro1.setId(1);
        libro1.setTitolo("Libro bello");
        libro1.setAutore("Pietro");
        libro1.setCodice(12345);
        libri.add(libro1);

        Libro libro2 = new Libro();
        libro2.setId(2);
        libro2.setTitolo("Libro brutto");
        libro2.setAutore("Lombardi");
        libro2.setCodice(98765);
        libri.add(libro2);
    }

    @Override
    public List<Libro> getAll() {
        return libri;
    }

    @Override
    public String create(Libro nuovoLibro) {


        if (nuovoLibro == null || nuovoLibro.getCodice() <= 0 || nuovoLibro.getId() <= 0 || nuovoLibro.getTitolo() == null){
            return "Impossibile registrare libro: dati mancanti o non validi";
        }

        for (Libro libroInLista : libri) {
            if (nuovoLibro.getId() == libroInLista.getId()) {
                return "Impossibile registrare 2 libri con lo stesso Id";
            }
        }

        libri.add(nuovoLibro);
        return "Libro registrato con successo";
    }
}