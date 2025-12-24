# Manuelni Test Case-ovi - SauceDemo

## Login Testovi

| ID | Title | Preconditions | Steps | Expected Result |
|----|-------|---------------|-------|-----------------|
| C1 | Verify valid login | User on Login page | 1. Enter `standard_user`<br>2. Enter `secret_sauce`<br>3. Click Login | Redirect to Products page |
| C2 | Verify invalid username | User on Login page | 1. Enter `invalid_user`<br>2. Enter `secret_sauce`<br>3. Click Login | Error: "Epic sadface" |
| C3 | Verify empty fields | User on Login page | 1. Leave fields empty<br>2. Click Login | Error message displayed |
| C13 | Verify locked_out_user | User on Login page | 1. Enter `locked_out_user`<br>2. Enter `secret_sauce`<br>3. Click Login | Error: "Sorry, this user has been locked out" |

## Cart & Checkout Testovi

| ID | Title | Preconditions | Steps | Expected Result |
|----|-------|---------------|-------|-----------------|
| C4 | Add product to cart | User logged in | 1. Click 'Add to cart' (Backpack)<br>2. Open cart | Product in cart |
| C5 | Remove from cart | Product in cart | 1. Go to Cart<br>2. Click 'Remove' | Product removed |
| C6 | Continue shopping | Product in cart | 1. Go to Cart<br>2. Click 'Continue Shopping' | Back to Products page |
| C7 | Complete checkout | Product in cart | 1. Checkout → Enter data → Continue → Finish | Order confirmation |
| C8 | Checkout missing info | Product in cart | 1. Checkout → Leave Postal empty → Continue | Error message |
| C11 | Checkout empty cart | Cart empty | 1. Go to Cart → Checkout | Cannot proceed |
| C15 | Remove all items | Items in cart | 1. Remove all → Try Checkout | Cannot checkout |

## Sort & Navigation

| ID | Title | Preconditions | Steps | Expected Result |
|----|-------|---------------|-------|-----------------|
| C9 | Sort by price low-high | User logged in | 1. Select 'Price (low to high)' | Products sorted correctly |
| C10 | Logout | User logged in | 1. Menu → Logout | Back to Login page |
| C12 | Direct inventory access | User logged out | 1. Go to `/inventory.html` | Redirect to Login |

## Edge Cases

| ID | Title | Preconditions | Steps | Expected Result |
|----|-------|---------------|-------|-----------------|
| C14 | Invalid postal code | Product in cart | 1. Checkout → Enter letters in Postal → Continue | Error or validation |
