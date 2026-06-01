package pe.edu.upeu.service.impl;

import pe.edu.upeu.dto.MenuMenuItenTO;
import pe.edu.upeu.service.IMenuMenuItemDao;
import java.util.*;

public class MenuMenuItemDaoImp implements IMenuMenuItemDao {

    @Override
    public List<MenuMenuItenTO> listaAccesos(String perfil, Properties idioma) {
        List<MenuMenuItenTO> lista = new ArrayList<>();

        lista.add(new MenuMenuItenTO("miprincipal", "/view/login.fxml",
                idioma.getProperty("menu.nombre.principal"),
                idioma.getProperty("menuitem.nombre.salir"), "Salir", "S"));
        lista.add(new MenuMenuItenTO("miproducto", "/view/main_producto.fxml",
                "Producto", "Adm. Producto", "Gestión Productos", "T"));
        lista.add(new MenuMenuItenTO("micliente", "/view/main_cliente.fxml",
                "Venta", "Reg. Cliente", "Gestionar Cliente", "T"));
        lista.add(new MenuMenuItenTO("miventa", "/view/main_venta.fxml",
                "Venta", "Reg. Venta", "Gestionar Ventas", "T"));
        lista.add(new MenuMenuItenTO("mireporte", "/view/main_reporte.fxml",
                "Venta", "Reporte. Ventas", "Gestionar Reportes", "T"));

        List<MenuMenuItenTO> accesoReal = new ArrayList<>();
        accesoReal.add(lista.get(0));

        switch (perfil) {
            case "Vendedor":
                accesoReal.add(lista.get(2));
                accesoReal.add(lista.get(3));
                break;
            case "Administrador":
                accesoReal = lista;
                break;
            default:
                throw new AssertionError();
        }
        return accesoReal;
    }

    @Override
    public Map<String, String[]> accesosAutorizados(List<MenuMenuItenTO> accesos) {
        Map<String, String[]> menuConfig = new HashMap<>();
        for (MenuMenuItenTO menu : accesos) {
            menuConfig.put("mi" + menu.getIdNombreObj(),
                    new String[]{menu.getRutaFile(), menu.getNombreTab(), menu.getTipoTab()});
        }
        return menuConfig;
    }
}