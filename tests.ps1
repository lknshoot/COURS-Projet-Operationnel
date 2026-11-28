$url = "http://localhost:8081/api"
$headers = @{ "Content-Type" = "application/json" }

# Client: creation et test de client (test = OK)
$client = '{"firstname":"Awa","lastname":"Diop","email":"awa.diop@test.sn"}'
Invoke-RestMethod -Uri "$url/clients" -Method Post -Headers $headers -Body $client

# Produit: creation et test d'un produit (test : OK)
$produit = '{"name":"Clavier","price":15000}'
Invoke-RestMethod -Uri "$url/products" -Method Post -Headers $headers -Body $produit

# Commande: creation et test d'une commande de 2 lignes (test  : OK, quantity = 3, totalPrice = 45000)
$commande = '{"clientId":1,"lines":[{"productId":1,"quantite":2}]}'
Invoke-RestMethod -Uri "$url/orders" -Method Post -Headers $headers -Body $commande

# Verification
Invoke-RestMethod -Uri "$url/orders" | ConvertTo-Json -Depth 5

