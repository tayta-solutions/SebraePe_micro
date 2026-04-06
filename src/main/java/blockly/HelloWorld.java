package blockly;

import cronapi.*;
import cronapi.rest.security.CronappSecurity;
import java.util.concurrent.Callable;
import org.springframework.web.bind.annotation.*;


@RestController
@CronapiMetaData(type = "blockly")
@CronappSecurity(post = "Public", get = "Public", execute = "Public", delete = "Public", put = "Public")
public class HelloWorld {

public static final int TIMEOUT = 300;

/**
 *
 * @param Nome
 * @param Sobrenome
 * @param Idade
 * @param NomeMae
 *
 * @author Rafael Juan Cardoso Martins
 * @since 31/03/2026, 16:13:18
 *
 */
public static Var CadastrarCliente(@ParamMetaData(description = "Nome", id = "785cb929") @RequestBody(required = false) Var Nome, @ParamMetaData(description = "Sobrenome", id = "346e1c42") Var Sobrenome, @ParamMetaData(description = "Idade", id = "4ff55c6c") Var Idade, @ParamMetaData(description = "NomeMae", id = "d642f01c") Var NomeMae) throws Exception {
 return new Callable<Var>() {

   public Var call() throws Exception {
    if (
    cronapi.logic.Operations.isNullOrEmpty(Nome).getObjectAsBoolean()) {
        return Var.valueOf(
        Var.valueOf("O campo \"Nome\" não pode ser vazio"));
    }
    cronapi.database.Operations.insert(Var.valueOf("app.entity.Cliente"),Var.valueOf("id",
    cronapi.util.Operations.generateUUID()),Var.valueOf("idade",Idade),Var.valueOf("name",Nome),Var.valueOf("nomeMae",NomeMae),Var.valueOf("sobrenome",Sobrenome));
    return
Var.valueOf("Cadastrado com sucesso");
   }
 }.call();
}

/**
 *
 * HelloWorld
 *
 * @author Rafael Juan Cardoso Martins
 * @since 31/03/2026, 16:13:18
 *
 */
@RequestMapping(path = "/api/v1/HelloWorld", method = RequestMethod.GET, consumes = "*/*")
@CronappSecurity(post = "None", get = "Public", execute = "None", delete = "None", put = "None")
public static Var Executar() throws Exception {
 return new Callable<Var>() {

   public Var call() throws Exception {
    return
Var.valueOf("Hello, World!");
   }
 }.call();
}

}

