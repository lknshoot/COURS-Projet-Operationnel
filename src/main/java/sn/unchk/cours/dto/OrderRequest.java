package sn.unchk.cours.dto;

import sn.unchk.cours.entity.Order;

import java.util.List;

public record OrderRequest  (Long clientId, List<OrderLineRequest> lines){
}
