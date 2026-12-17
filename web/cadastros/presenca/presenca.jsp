<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="/header.jsp"/>
<jsp:include page="/menu.jsp"/>

<div class="container-fluid">
    <h1 class="h3 mb-2 text-gray-800">Presenças</h1>
    <p class="mb-4">Controle de Presenças</p>

    <a class="btn btn-success mb-4" href="${pageContext.request.contextPath}/PresencaNovo">
        <i class="fas fa-sticky-note"></i>
        <strong>Novo</strong>
    </a>

    <div class="card shadow">
        <div class="card-body">
            <table id="datatable" class="display">
                <thead>
                    <tr>
                        <th align="left">Id</th>
                        <th align="left">Data</th>
                        <th align="left">Cliente</th>
                        <th align="left">Turma</th>
                        <th align="left">Situação</th>
                        <th align="center">Excluir</th>
                        <th align="center">Alterar</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="presenca" items="${presencas}">
                        <tr>
                            <td align="left">${presenca.id}</td>
                            <td align="left"><fmt:formatDate pattern="dd/MM/yyyy" value="${presenca.dataPresenca}"/></td>
                            <td align="left">${presenca.cliente.nomeCliente}</td>
                            <td align="left">
                                ${presenca.turma.modalidade.nomeModalidade} - ${presenca.turma.nomeDiaSemana}
                                <fmt:formatDate pattern="HH:mm" value="${presenca.turma.horario}"/>
                            </td>
                            <td align="left">${presenca.presente ? 'Presente' : 'Falta'}</td>
                            <td align="center">
                                <a href="#" title="Excluir" onclick="deletar(${presenca.id})">
                                    <button>Excluir</button>
                                </a>
                            </td>
                            <td align="center">
                                <a href="${pageContext.request.contextPath}/PresencaCarregar?id=${presenca.id}">
                                    <button>Alterar</button>
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>

<script>
    $(document).ready(function () {
        $('#datatable').DataTable({
            "order": [],
            "oLanguage": {
                "sLengthMenu": "Mostrar _MENU_ registros",
                "sZeroRecords": "Nenhum registro encontrado.",
                "sInfo": "Mostrando de _START_ até _END_ de _TOTAL_ registros",
                "sInfoEmpty": "Mostrando de 0 até 0 de 0 registros",
                "sInfoFiltered": "",
                "sSearch": "Buscar:",
                "oPaginate": {
                    "sFirst": "Primeiro",
                    "sPrevious": "Anterior",
                    "sNext": "Seguinte",
                    "sLast": "Último"
                }
            }
        });
    });

    function deletar(codigo) {
        Swal.fire({
            title: 'Você tem certeza?',
            text: "Você não poderá recuperar depois!",
            icon: 'warning',
            showCancelButton: true,
            confirmButtonColor: '#3085d6',
            cancelButtonColor: '#d33',
            confirmButtonText: 'Sim, apague a presença!',
            cancelButtonText: 'Cancelar'
        }).then((result) => {
            if (result.isConfirmed) {
                $.ajax({
                    type: 'post',
                    url: '${pageContext.request.contextPath}/PresencaExcluir',
                    data: { id: codigo },
                    success: function (data) {
                        if (data == 1) {
                            Swal.fire({
                                icon: 'success',
                                title: 'Sucesso',
                                text: 'Presença excluída com sucesso!',
                                showConfirmButton: false,
                                timer: 2000
                            }).then(function () {
                                window.location.href = "${pageContext.request.contextPath}/PresencaListar";
                            });
                        } else {
                            Swal.fire({
                                icon: 'error',
                                title: 'Erro',
                                text: 'Não foi possível excluir a presença!',
                                showConfirmButton: false,
                                timer: 2000
                            });
                        }
                    },
                    error: function () {
                        window.location.href = "${pageContext.request.contextPath}/PresencaListar";
                    }
                });
            }
        });
    }
</script>
<%@include file="/footer.jsp"%>
