package ec.gob.iess.caso.practico.servicio;

import ec.gob.iess.caso.practico.entidad.ClienteEntidad;
import ec.gob.iess.caso.practico.entidad.CuentaEntidad;
import ec.gob.iess.caso.practico.repositorio.CuentaRepositorio;
import ec.gob.iess.caso.practico.repositorio.ClienteRepositorio;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class CuentaServicio {
    @Inject CuentaRepositorio repo;
    @Inject ClienteRepositorio clienteRepo;

    public List<CuentaEntidad> listar(){ return repo.listAll(); }
    public CuentaEntidad obtener(Long id){ return repo.findById(id); }

    @Transactional public CuentaEntidad crear(CuentaEntidad c, Long idCliente){
        ClienteEntidad cli = clienteRepo.findById(idCliente);
        c.setCliente(cli);
        repo.persist(c);
        return c;
    }

    @Transactional public CuentaEntidad actualizar(Long id, CuentaEntidad nuevo, Long idCliente){
        CuentaEntidad c = repo.findById(id);
        if(c==null) return null;
        if(idCliente!=null){ c.setCliente(clienteRepo.findById(idCliente)); }
        c.setNumeroCuenta(nuevo.getNumeroCuenta());
        c.setTipoCuenta(nuevo.getTipoCuenta());
        c.setSaldoInicial(nuevo.getSaldoInicial());
        c.setEstado(nuevo.getEstado());
        c.setUsuarioCreacion(nuevo.getUsuarioCreacion());
        c.setIpEquipo(nuevo.getIpEquipo());
        return c;
    }

    @Transactional public boolean eliminar(Long id){ return repo.deleteById(id); }
}
